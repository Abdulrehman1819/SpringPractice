package com.example.MySpringPractice.DTOS;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Data
public class userRequest {
    private String name;
    private String email;
    private String role;
    private String password;
}
