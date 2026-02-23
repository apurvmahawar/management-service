package com.preview.management_service.user.service;

import com.preview.management_service.user.User;
import com.preview.management_service.user.db.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public Optional<User> findById(UUID id){
        return userRepository.findById(id);
    }

    public UUID create(User user){
        userRepository.insert(user);
        return user.id();
    }

    public void delete(UUID id){
        userRepository.deleteById(id);
    }

    public List<User> findAll(){
        return userRepository.findAll();
    }

    public void update(UUID id, User user){
        if(userRepository.existsById(id)){
            userRepository.save(user);
        } else {
            throw new RuntimeException("User with id " + id + " not found");
        }

    }
}
