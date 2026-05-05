package com.example.MySpringPractice.DTOS;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;
@Data

public class UserResponse {
    private String name;
    private List<BookResponse> bookList=new ArrayList<>();
}
