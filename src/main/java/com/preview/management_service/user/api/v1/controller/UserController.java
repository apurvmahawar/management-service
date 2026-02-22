package com.preview.management_service.user.api.v1.controller;

import com.preview.management_service.common.IdResponse;
import com.preview.management_service.user.User;
import com.preview.management_service.user.api.v1.dtos.UserCreateRequestDto;
import com.preview.management_service.user.api.v1.mapper.UserMapper;
import com.preview.management_service.user.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/user")
@AllArgsConstructor
public class UserController {
    private final UserService userService;
    private final UserMapper mapper;

    @GetMapping("/{id}")
    public Optional<User> getById(@PathVariable UUID id) {
        return userService.findById(id);
    }

    @PostMapping
    public IdResponse create(@RequestBody UserCreateRequestDto user) {
        return new IdResponse(userService.create(mapper.toUser(user)));
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable UUID id) {
        userService.delete(id);
    }

    @GetMapping
    public List<User> getAll() {
        return userService.findAll();
    }

    /*@PutMapping("/{id}")
    public void update(@PathVariable String id, @RequestBody User user) {

    }*/
}
