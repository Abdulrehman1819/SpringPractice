package com.example.MySpringPractice.controller;

import com.example.MySpringPractice.DTOS.UserRequest;
import com.example.MySpringPractice.DTOS.UserResponse;
import com.example.MySpringPractice.model.User;
import com.example.MySpringPractice.repository.UserRepo;
import com.example.MySpringPractice.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LibraryController {
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    UserService service;
    @Autowired
    UserRepo repo;
@GetMapping("/")
    public String start(){
    return "First Page";
}
@PostMapping("signup")
    private UserResponse addUser(@RequestBody UserRequest user){
    user.setPassword(passwordEncoder.encode(user.getPassword()));
    return service.addUser(user);
}
}
