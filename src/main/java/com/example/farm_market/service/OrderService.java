package com.example.farm_market.service;

import com.example.farm_market.model.dto.OrderDto;
import java.util.List;

public interface OrderService {
    List<OrderDto> getOrders();
    void addOrder(OrderDto orderDto);
    void updateOrder(Integer orderId, String ordername);
    void deleteOrder(Integer orderId);
}
