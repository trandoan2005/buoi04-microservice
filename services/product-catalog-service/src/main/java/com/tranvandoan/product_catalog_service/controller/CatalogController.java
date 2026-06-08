package com.tranvandoan.product_catalog_service.controller;

import com.tranvandoan.product_catalog_service.dto.Product;
import com.tranvandoan.product_catalog_service.feign.ProductFeignClient;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/catalog")
public class CatalogController {

    @Autowired
    private ProductFeignClient productFeignClient;

    @GetMapping
    public List<Product> getCatalog() {
        return productFeignClient.getAllProducts();
    }

    @GetMapping("/{id}")
    public Product getCatalogProduct(
            @PathVariable Long id) {

        return productFeignClient.getProduct(id);
    }
}
