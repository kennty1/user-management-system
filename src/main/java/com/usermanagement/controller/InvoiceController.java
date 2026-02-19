package com.usermanagement.controller;

import com.usermanagement.dto.CreateInvoiceRequest;
import com.usermanagement.dto.InvoiceResponse;
import com.usermanagement.service.InvoiceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/invoices")
@RequiredArgsConstructor
public class InvoiceController {

    private final InvoiceService invoiceService;

    @PostMapping  // Just this - no path needed
    public ResponseEntity<InvoiceResponse> createInvoice(@RequestBody CreateInvoiceRequest request) {
        InvoiceResponse response = invoiceService.createInvoice(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/auth/{userId}")
    public ResponseEntity<List<InvoiceResponse>> getUserInvoices(@PathVariable Long userId) {
        List<InvoiceResponse> invoices = invoiceService.getUserInvoices(userId);
        return ResponseEntity.ok(invoices);
    }

    @GetMapping("/{id}")
    public ResponseEntity<InvoiceResponse> getInvoice(@PathVariable Long id) {
        InvoiceResponse invoice = invoiceService.getInvoiceById(id);
        return ResponseEntity.ok(invoice);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInvoice(@PathVariable Long id) {
        invoiceService.deleteInvoice(id);  // Also fixed: should be instance, not static
        return ResponseEntity.noContent().build();
    }
}