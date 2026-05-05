package com.example.MySpringPractice.service;

import com.example.MySpringPractice.DTOS.BookRequest;
import com.example.MySpringPractice.DTOS.BookResponse;
import com.example.MySpringPractice.DTOS.UserRequest;
import com.example.MySpringPractice.DTOS.UserResponse;
import com.example.MySpringPractice.model.Book;
import com.example.MySpringPractice.model.User;
import com.example.MySpringPractice.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class UserService {
    @Autowired
    private UserRepo repo;
    public UserResponse addUser(UserRequest requestDto) {
        User user=new User();
        user.setName(requestDto.getName());
        user.setPassword(requestDto.getPassword());
        user.setEmail(requestDto.getEmail());
        user.setRole(requestDto.getRole());


        for(int i=0;i<requestDto.getBook().size();i++){
            Book book=new Book();
        book.setUser(user);
        book.setTitle((requestDto.getBook().get(i).getTitle()));
        book.setDescription(requestDto.getBook().get(i).getDescription());
        user.getBookList().add(book);
        }
        repo.save(user);
        UserResponse userResponse=new UserResponse();
        userResponse.setName(user.getName());
        for(int i=0;i<user.getBookList().size();i++){
            BookResponse bookResponse=new BookResponse();
            bookResponse.setTitle(user.getBookList().get(i).getTitle());
            bookResponse.setDescription(user.getBookList().get(i).getDescription());
            userResponse.getBookList().add(bookResponse);
        }
        return userResponse;
    }
}
