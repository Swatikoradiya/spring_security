package com.security.jwt.service;

import com.security.jwt.dto.UserRequest;
import com.security.jwt.model.Users;

import java.util.List;

public interface UserService {

    Users addUser(UserRequest userRequest);

    List<Users> getAllUsers();

    String login(String email);
}
