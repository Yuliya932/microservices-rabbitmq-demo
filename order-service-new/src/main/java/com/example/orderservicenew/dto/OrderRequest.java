package com.example.orderservicenew.dto;

import lombok.Data;

@Data
public class OrderRequest {
    private String customerName;
    private String customerEmail;
    private String productName;
    private Integer quantity;
    private Double price;
}