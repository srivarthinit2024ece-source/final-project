package com.example.farm_market.model.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductDto {
    private Integer productid;
    private String name;
    private String category;
    private Double price;
    private Integer quantity;
    private Integer farmerId;
    private List<OrderDto> orders;
}
