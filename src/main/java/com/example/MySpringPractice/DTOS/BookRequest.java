package com.example.MySpringPractice.DTOS;

import lombok.Data;

@Data
public class BookRequest {
private String title;
private String description;
private Integer userId;
}
