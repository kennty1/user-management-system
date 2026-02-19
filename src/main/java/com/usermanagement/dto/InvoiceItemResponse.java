package com.usermanagement.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InvoiceItemResponse {
    private String productName;
    private String productDescription;
    private Integer quantity;
    private BigDecimal price;
    private BigDecimal lineTotal;
}
