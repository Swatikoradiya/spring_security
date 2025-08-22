package com.security.jwt.controller;

import com.security.jwt.dto.UserRequest;
import com.security.jwt.model.Users;
import com.security.jwt.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    UserService userService;

    @RequestMapping("/say-hello")
    public String sayHello() {
        return "Hello World !";
    }

    @RequestMapping("/admin")
    public String helloAdmin() {
        return "Hello Admin!";
    }

    @PostMapping("/add")
    public Users addUser(@RequestBody UserRequest users) {
        return userService.addUser(users);
    }

    @GetMapping("/get")
    public List<Users> getAllUsers() {
        return userService.getAllUsers();
    }
}
