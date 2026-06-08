package com.tranvandoan.order_service.controller;

import com.tranvandoan.order_service.dto.CartItem;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/carts")
public class CartController {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @PostMapping
    public String addToCart(
            @RequestBody CartItem item) {

        redisTemplate.opsForList()
                .rightPush("SHOPPING_CART", item);

        return "Added to carts";
    }

    @GetMapping
    public List<Object> getCart() {

        return redisTemplate.opsForList()
                .range("SHOPPING_CART", 0, -1);
    }

    @DeleteMapping
    public String clearCart() {

        redisTemplate.delete("SHOPPING_CART");

        return "Cart cleared";
    }
}
