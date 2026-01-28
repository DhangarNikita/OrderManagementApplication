package com.example.ordermanagement.service;

import com.example.ordermanagement.dto.OrderItemRequest;
import com.example.ordermanagement.dto.OrderRequest;
import com.example.ordermanagement.entity.Customer;
import com.example.ordermanagement.entity.OrderEntity;
import com.example.ordermanagement.entity.OrderItem;
import com.example.ordermanagement.entity.Product;
import com.example.ordermanagement.exception.ResourceNotFoundException;
import com.example.ordermanagement.repository.CustomerRepository;
import com.example.ordermanagement.repository.OrderRepository;
import com.example.ordermanagement.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {


    @Autowired
    private CustomerRepository customerRepo;


    @Autowired
    private ProductRepository productRepo;


    @Autowired
    private OrderRepository orderRepo;


    public OrderEntity placeOrder(OrderRequest request){


        Customer customer = customerRepo.findById(request.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));


        OrderEntity order = new OrderEntity();
        order.setCustomer(customer);


        List<OrderItem> items = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;


        for(OrderItemRequest i : request.getItems()){


            Product product = productRepo.findById(i.getProductId())
                    .orElseThrow(() -> new ResourceNotFoundException("Product not found"));


            if(product.getStock() < i.getQuantity()){
                throw new RuntimeException("Insufficient stock");
            }


            product.setStock(product.getStock() - i.getQuantity());
            productRepo.save(product);


            OrderItem item = new OrderItem();
            item.setProduct(product);
            item.setQuantity(i.getQuantity());
            item.setOrder(order);


            items.add(item);

            total = total.add(product.getPrice()
                    .multiply(BigDecimal.valueOf(i.getQuantity())));
        }

        order.setItems(items);
        order.setTotalAmount(total);


        return orderRepo.save(order);
    }


    public List<OrderEntity> getOrdersByCustomer(Long id){
        return orderRepo.findByCustomerId(id);
    }
}
