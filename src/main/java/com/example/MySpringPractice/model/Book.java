package com.example.MySpringPractice.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Book {
@Id
    @GeneratedValue
    private Integer id;
private String title;
private String description;

@ManyToOne
@JoinColumn(name = "user_id")
User user;
}
