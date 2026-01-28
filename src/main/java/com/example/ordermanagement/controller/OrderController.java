package com.example.ordermanagement.controller;

import com.example.ordermanagement.dto.OrderRequest;
import com.example.ordermanagement.entity.OrderEntity;
import com.example.ordermanagement.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService service;

    @PostMapping
    public OrderEntity place(@RequestBody OrderRequest request){
        return service.placeOrder(request);
    }

    @GetMapping("/customer/{id}")
    public List<OrderEntity> getByCustomer(@PathVariable Long id){
        return service.getOrdersByCustomer(id);
    }
}
