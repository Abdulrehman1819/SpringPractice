package com.example.MySpringPractice.repository;

import com.example.MySpringPractice.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User,Integer> {
    public User findUserByName(String username);
}
