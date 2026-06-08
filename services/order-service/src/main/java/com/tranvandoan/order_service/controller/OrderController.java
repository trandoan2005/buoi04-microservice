package com.tranvandoan.order_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.tranvandoan.order_service.dto.Product;
import com.tranvandoan.order_service.entity.Order;
import com.tranvandoan.order_service.feign.ProductFeignClient;
import com.tranvandoan.order_service.repository.OrderRepository;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderRepository repository;

    @Autowired
    private ProductFeignClient productFeignClient;

    @GetMapping
    public List<Order> getAllOrders() {
        return repository.findAll();
    }

    @PostMapping
    public Order saveOrder(@RequestBody Order order) {
        return repository.save(order);
    }

    @GetMapping("/{id}")
    public Order getOrder(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void deleteOrder(@PathVariable Long id) {
        repository.deleteById(id);
    }

    @GetMapping("/product/{id}")
    public Product getProductInfo(@PathVariable Long id) {
        return productFeignClient.getProduct(id);
    }
}
