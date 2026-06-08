package com.tranvandoan.user_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.tranvandoan.user_service.entity.User;
import com.tranvandoan.user_service.repository.UserRepository;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserRepository repository;

    @GetMapping
    public List<User> getAllUsers() {
        return repository.findAll();
    }

    @PostMapping
    public User saveUser(@RequestBody User user) {
        return repository.save(user);
    }
}
