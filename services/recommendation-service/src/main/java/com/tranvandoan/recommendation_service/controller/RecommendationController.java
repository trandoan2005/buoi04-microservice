package com.tranvandoan.recommendation_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.tranvandoan.recommendation_service.dto.Product;
import com.tranvandoan.recommendation_service.feign.ProductFeignClient;

@RestController
@RequestMapping("/recommendations")
public class RecommendationController {

    @Autowired
    private ProductFeignClient productFeignClient;

    @GetMapping("/{id}")
    public Product recommend(@PathVariable Long id) {
        return productFeignClient.getProduct(id);
    }
}
