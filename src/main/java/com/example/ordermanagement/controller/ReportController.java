package com.example.ordermanagement.controller;

import com.example.ordermanagement.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/reports")
public class ReportController {

    @Autowired
    private OrderRepository repo;

    @GetMapping("/total-orders-by-customer")
    public Map<Long, Long> totalOrders(){
        return repo.findAll().stream()
                .collect(Collectors.groupingBy(o -> o.getCustomer().getId(), Collectors.counting()));
    }

    @GetMapping("/top-5-customers")
    public List<Long> top5(){
        return repo.findAll().stream()
                .collect(Collectors.groupingBy(o -> o.getCustomer().getId(), Collectors.counting()))
                .entrySet().stream()
                .sorted(Map.Entry.<Long,Long>comparingByValue().reversed())
                .limit(5)
                .map(Map.Entry::getKey)
                .toList();
    }
}
