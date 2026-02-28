package com.user.controller;

import com.user.modal.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @GetMapping("/user")
    public User getUser(){
        User user = new User();
        user.setFullName("John Doe");
        user.setEmail("doe@gmail.com");
        user.setPhone("1234567890");
        user.setRole("customer");
        return user;
    }
}
