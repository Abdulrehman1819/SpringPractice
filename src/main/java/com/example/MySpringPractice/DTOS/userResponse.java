package com.example.MySpringPractice.DTOS;

import com.example.MySpringPractice.model.Book;
import jakarta.persistence.Entity;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;
@Data

public class userResponse {
    private String name;
    private List<Book> bookList=new ArrayList<>();
}
