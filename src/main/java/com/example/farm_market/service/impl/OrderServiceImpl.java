package com.example.farm_market.service.impl;

import com.example.farm_market.model.dto.OrderDto;
import com.example.farm_market.model.entity.OrderEntity;
import com.example.farm_market.repository.OrderRepository;
import com.example.farm_market.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class OrderServiceImpl implements OrderService {
@Autowired
private OrderRepository orderRepository;
    @Override
    public List<OrderDto> getOrders() {
          List<OrderDto> orderDtos = new ArrayList<>();
          List<OrderEntity> orderEntities = orderRepository.findAll();
          for (OrderEntity orderEntity : orderEntities) {
              OrderDto orderDto = new OrderDto();
              orderDto.setOrderName(orderEntity.getOrderName());
              orderDto.setPrice(orderEntity.getPrice());
              orderDto.setQuantity(orderEntity.getQuantity());
              orderDtos.add(orderDto);
          }
          return orderDtos;
    }

    @Override
    public void addOrder(OrderDto orderDto) {
            OrderEntity orderEntity = new OrderEntity();
            orderEntity.setOrderName(orderDto.getOrderName());
            orderEntity.setPrice(100.0);
            orderEntity.setQuantity(1);
            orderRepository.save(orderEntity);
    }
    @Override
    public void updateOrder(Integer orderId, String ordername) {
        OrderEntity orderEntity = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found with ID: " + orderId));
        orderEntity.setOrderName(ordername);
        orderRepository.save(orderEntity);
    }


    @Override
    public void deleteOrder(Integer orderId) {
   if(orderRepository.existsById(orderId)){
       orderRepository.deleteById(orderId);
   }
   else{
       throw new RuntimeException("Order not found with ID: " + orderId);
   }

    }
}
