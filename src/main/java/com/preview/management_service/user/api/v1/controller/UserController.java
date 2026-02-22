package com.preview.management_service.user.api.v1.controller;

import com.preview.management_service.user.User;
import com.preview.management_service.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    UserService userService;

    @GetMapping("/{id}")
    public Optional<User> findById(@PathVariable UUID id){
        return userService.findById(id);
    }

    @PostMapping
    public void save(User user){
        userService.save(user);
    }
}
