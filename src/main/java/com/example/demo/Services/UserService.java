package com.example.demo.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.User;
import com.example.demo.Repo.UserRepository;


@Service
public class UserService {

    @Autowired
    private UserRepository userRepo;

    public User signup(User user) {

        
        if (user.getAge() < 13) {
            throw new RuntimeException("User must be 13+");
        }

        User existing = userRepo.findByEmail(user.getEmail());
        if (existing != null) {
            throw new RuntimeException("Email already exists");
        }

        return userRepo.save(user);
    }

    
    public User login(String email, String password) {

        User user = userRepo.findByEmail(email);

        if (user != null && user.getPassword().equals(password)) {
            return user;
        }

        return null;
    }
}