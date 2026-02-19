package com.usermanagement.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//import java.math.BigDecimal;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InvoiceResponse {
    private Long id;
    private String invoiceNumber;
    private String username;
    private String firstName;
    private String email;
    private List<InvoiceItemResponse> items;
    private BigDecimal total;
    private LocalDateTime createdAt;
    private String customerName;
    private String customerEmail;

    // ✅ Fixed - actually sets the total
    public void setTotalAmount(Double totalAmount) {
        this.total = totalAmount != null ? BigDecimal.valueOf(totalAmount) : BigDecimal.ZERO;
    }

   // public void getCustomerName(String customerName) {
     // this.customerName = customerName;
   // }

   // public void getCustomerEmail(String customerEmail) {
     // this.customerEmail = customerEmail;
   // }
}