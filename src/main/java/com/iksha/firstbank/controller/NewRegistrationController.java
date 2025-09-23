package com.iksha.firstbank.controller;


import java.util.List;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.iksha.firstbank.model.User;
import com.iksha.firstbank.repository.UserRepository;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/newregistration")
public class NewRegistrationController {

     @Autowired
    private UserRepository userRepository;

    @PostMapping("/add")
    public ResponseEntity<String> addUser(@Valid @RequestBody User user) {
        System.out.println("entering add method");
        userRepository.save(user);
        System.out.println("successfully added user");
        return ResponseEntity.ok("User added successfully!");
    }

     @GetMapping
    public String register() {
        return "User registered successfully!";
    }

     // Fetch all users
     @GetMapping("/users")
     public ResponseEntity<List<User>> getAllUsers() {
         List<User> users = userRepository.findAll();
         return ResponseEntity.ok(users);
     }

    @GetMapping("/validate/{userName}")
        public ResponseEntity<String> validateUserName(@PathVariable String userName) {
            Optional<User> user = userRepository.findByUserName(userName);
            if (user.isPresent()) {
                return ResponseEntity.ok("UserName is already taken.");
            } else {
                return ResponseEntity.ok("UserName is available.");
            }
    }

     @GetMapping("/users/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        Optional<User> user = userRepository.findById(id);
        if (user.isPresent()) {
            return ResponseEntity.ok(user.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/test")
    public String testEndpoint() {
        return "Test endpoint is working!";
    }
}
