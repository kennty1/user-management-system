package com.usermanagement.service;

import com.usermanagement.Entity.*;
import com.usermanagement.dto.*;
import com.usermanagement.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InvoiceService {

    private final InvoiceRepository invoiceRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    @Transactional
    public Invoice saveRawInvoice(Invoice invoice) {
        if (invoice.getInvoiceNumber() == null) {
            invoice.setInvoiceNumber("INV-" + System.currentTimeMillis());
        }
        invoice.setCreatedAt(LocalDateTime.now());

        if (invoice.getItems() != null) {
            for (InvoiceItem item : invoice.getItems()) {
                item.setInvoice(invoice);
            }
            double total = invoice.getItems().stream()
                    .mapToDouble(item -> item.getUnitPrice().multiply(
                            BigDecimal.valueOf(item.getQuantity())).doubleValue())
                    .sum();
            invoice.setTotalAmount(total);
        }
        return invoiceRepository.save(invoice);
    }

    public void deleteInvoice(Long id) {
        invoiceRepository.deleteById(id);
    }

    @Transactional
    public InvoiceResponse createInvoice(CreateInvoiceRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Invoice invoice = new Invoice();
        invoice.setUser(user);
        invoice.setInvoiceNumber("INV-" + System.currentTimeMillis());
        invoice.setCreatedAt(LocalDateTime.now());
        invoice.setCustomerName(request.getCustomerName());
        invoice.setCustomerEmail(request.getCustomerEmail());

        List<InvoiceItem> items = new ArrayList<>();
        BigDecimal totalInvoiceAmount = BigDecimal.ZERO;

        for (InvoiceItemRequest itemReq : request.getItems()) {
            Product product = productRepository.findById(itemReq.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));


            if (product.getQuantity() < itemReq.getQuantity()) {
                throw new RuntimeException("Insufficient stock for product: "
                        + product.getName() + ". Available: " + product.getQuantity());
            }


            product.setQuantity(product.getQuantity() - itemReq.getQuantity());
            productRepository.save(product);

            InvoiceItem item = new InvoiceItem();
            item.setInvoice(invoice);
            item.setProduct(product);
            item.setProductName(product.getName());
            item.setProductDescription(product.getDescription());
            item.setQuantity(itemReq.getQuantity());
            item.setUnitPrice(BigDecimal.valueOf(product.getPrice()));

            BigDecimal total = BigDecimal.valueOf(product.getPrice())
                    .multiply(BigDecimal.valueOf(itemReq.getQuantity()));
            item.setTotal(total);

            items.add(item);
            totalInvoiceAmount = totalInvoiceAmount.add(total);
        }

        invoice.setItems(items);
        invoice.setTotalAmount(totalInvoiceAmount.doubleValue());

        Invoice savedInvoice = invoiceRepository.save(invoice);
        return toResponse(savedInvoice);
    }

    public List<InvoiceResponse> getUserInvoices(Long userId) {
        return invoiceRepository.findByUser_Id(userId).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public InvoiceResponse getInvoiceById(Long id) {
        Invoice invoice = invoiceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Invoice not found"));
        return toResponse(invoice);
    }

    private InvoiceResponse toResponse(Invoice invoice) {
        InvoiceResponse response = new InvoiceResponse();
        response.setId(invoice.getId());
        response.setInvoiceNumber(invoice.getInvoiceNumber());
        response.setTotalAmount(invoice.getTotalAmount());
        response.setCreatedAt(invoice.getCreatedAt());
        response.setCustomerName(invoice.getCustomerName());
        response.setCustomerEmail(invoice.getCustomerEmail());

        if (invoice.getUser() != null) {
            response.setUsername(invoice.getUser().getUsername());
            response.setFirstName(invoice.getUser().getFirstName());
            response.setEmail(invoice.getUser().getEmail());
        }
        if (invoice.getItems() != null) {
            List<InvoiceItemResponse> itemResponses = invoice.getItems().stream()
                    .map(this::toItemResponse)
                    .collect(Collectors.toList());
            response.setItems(itemResponses);
        }
        return response;
    }

    private InvoiceItemResponse toItemResponse(InvoiceItem item) {
        InvoiceItemResponse response = new InvoiceItemResponse();
        response.setProductName(item.getProductName());
        response.setProductDescription(item.getProductDescription());
        response.setQuantity(item.getQuantity());
        response.setPrice(item.getPrice());
        response.setLineTotal(item.getTotal());
        return response;
    }
}