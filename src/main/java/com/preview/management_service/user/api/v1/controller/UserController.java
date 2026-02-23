package com.preview.management_service.user.api.v1.controller;

import module java.base;
import com.preview.management_service.common.IdResponse;
import com.preview.management_service.user.api.v1.dtos.UserCreateRequestDto;
import com.preview.management_service.user.api.v1.dtos.UserDto;
import com.preview.management_service.user.api.v1.dtos.UserUpdateRequestDto;
import com.preview.management_service.user.api.v1.mapper.UserMapper;
import com.preview.management_service.user.service.UserService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import lombok.val;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@AllArgsConstructor
@Tag(name = "User API", description = "Operations related to users.")
public class UserController {
    private final UserService userService;
    private final UserMapper mapper;

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getById(@PathVariable UUID id) {
        val user = userService.findById(id);
        if (user != null && user.isPresent()) {
            return new ResponseEntity<>(mapper.toUserDto(user.get()), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    public ResponseEntity<IdResponse> create(@RequestBody UserCreateRequestDto userCreateRequestDto) {
        val id = userService.create(mapper.toUser(userCreateRequestDto));
        return new ResponseEntity<>(new IdResponse(id), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteById(@PathVariable UUID id) {
        try {
            userService.delete(id);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping
    public ResponseEntity<List<UserDto>> getAll() {
        return new ResponseEntity<>(
                userService.findAll().stream().map(mapper::toUserDto).toList(),
                HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable UUID id,
                                    @RequestBody UserUpdateRequestDto userUpdateRequestDto) {
        try{
            userService.update(id, mapper.toUser(id, userUpdateRequestDto));
            return new ResponseEntity<>(HttpStatus.OK);
        }catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }

    }
}
