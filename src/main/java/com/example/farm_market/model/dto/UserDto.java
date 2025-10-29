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
public class UserDto {
    private Integer userId;
    private String name;
    private String username;
    private String password;
    private String role;
    private List<ProductDto> products;
    private List<OrderDto> orders;
}

