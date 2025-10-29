package com.example.farm_market.controller;

import com.example.farm_market.model.dto.OrderDto;
import com.example.farm_market.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {
 @Autowired
    private OrderService orderService;

 @GetMapping
 public List<OrderDto> getOrders()
 {
     return orderService.getOrders();
 }
 @PostMapping
 public ResponseEntity<String> addOrder(@RequestBody OrderDto orderDto)
 {
     orderService.addOrder(orderDto);
     return ResponseEntity.ok().body("order has been added");
 }
 @PutMapping("/{orderid}/{name}")
 public ResponseEntity<String> updateOrder(@PathVariable("orderId") Integer orderId,
                                           @PathVariable("ordername") String ordername)
 {
     orderService.updateOrder(orderId,ordername);
     return ResponseEntity.ok().body("order has been updated");
 }
 @DeleteMapping("/{orderid}")
 public ResponseEntity<String> deleteOrder(@PathVariable("orderId") Integer orderId)
 {
     orderService.deleteOrder(orderId);
     return ResponseEntity.ok().body("order has been deleted");
 }
}
