package com.example.orderservicenew.model;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Order implements Serializable {
    private Long id;
    private String customerName;
    private String customerEmail;
    private String productName;
    private Integer quantity;
    private Double price;
    private String status;
}