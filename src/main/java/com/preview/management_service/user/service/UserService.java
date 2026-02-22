package com.preview.management_service.user.service;

import com.preview.management_service.user.User;
import com.preview.management_service.user.db.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class UserService {
    @Autowired
    UserRepository userRepository;

    public Optional<User> findById(UUID id){
        return userRepository.findById(id);
    }

    public void save(User user){
        userRepository.save(user);
    }
}
