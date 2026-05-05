package com.example.MySpringPractice.DTOS;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

import java.util.List;

@Data
public class UserRequest {
    private Long userid;
    private String name;
    private String email;
    private String role;
    private String password;
    private List<BookRequest> book;
}
