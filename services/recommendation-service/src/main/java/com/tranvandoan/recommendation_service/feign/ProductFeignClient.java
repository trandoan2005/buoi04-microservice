package com.tranvandoan.recommendation_service.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.tranvandoan.recommendation_service.dto.Product;

@FeignClient(name = "PRODUCT-SERVICE")
public interface ProductFeignClient {

    @GetMapping("/products/{id}")
    Product getProduct(@PathVariable Long id);
}
