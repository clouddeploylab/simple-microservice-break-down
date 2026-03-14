package dev.sample.userservice.controller;


import dev.sample.userservice.model.User;
import dev.sample.userservice.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@RequestMapping("/api/v1/users")
@RestController
public class UserController {

    private final UserService userService;

    @GetMapping()
    public List<User> getAllUser(){
        return userService.getAllUsers();
    }


    @PostMapping()
    public User createUser(User user){
        return userService.createUser(user);
    }
}
