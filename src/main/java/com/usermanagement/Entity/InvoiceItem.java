package com.usermanagement.Entity;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "invoice_items")
public class InvoiceItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "invoice_id", nullable = false)
    private Invoice invoice;

    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(name = "product_name", nullable = false)
    private String productName;

    @Column(name = "product_description", nullable = false)
    private String productDescription;

    @Column(nullable = false)
    private Integer quantity;

    @Column(name = "unit_price", nullable = false, precision = 10, scale = 2)
    private BigDecimal unitPrice;

    @Column(name = "total", nullable = false, precision = 10, scale = 2)
    private BigDecimal total;

    @PrePersist
    @PreUpdate
    protected void calculatedLineTotal() {
        if (quantity != null && unitPrice != null) {
            total = unitPrice.multiply(BigDecimal.valueOf(quantity));
        }
    }
    public void calculateLineTotal() {
        if (quantity != null && unitPrice != null) {
            this.total = unitPrice.multiply(BigDecimal.valueOf(quantity));
        }
    }

    // ✅ All setters fixed - they were all empty before!
    public void setInvoice(Invoice invoice) {
        this.invoice = invoice;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setProductDescription(String productDescription) {
        this.productDescription = productDescription;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    // ✅ Fixed - renamed to setUnitPrice and uses BigDecimal
    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    // ✅ Fixed - getPrice() was calling itself infinitely
    public BigDecimal getPrice() {
        return unitPrice;
    }

    public String getProductName() {
        return productName;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public String getProductDescription() {
        return productDescription;
    }

    public Invoice getInvoice() {
        return invoice;
    }

    public Product getProduct() {
        return product;
    }

    public Long getId() {
        return id;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }
}