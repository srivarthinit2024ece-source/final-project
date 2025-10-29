package com.example.farm_market.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderDto {
    private Integer orderId;
    private String orderName;
    private Integer productId;
    private Integer buyerId;
    private Integer quantity;
    private Double price;
    private String status;
}
