package com.usermanagement.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateInvoiceRequest {
    private Long userId;
    private List<InvoiceItemRequest> items;
    private String customerName;
    private String customerEmail;


    public String setCustomerName() {
        return customerName;
    }

    public String setCustomerEmail() {
        return customerEmail;
    }
}