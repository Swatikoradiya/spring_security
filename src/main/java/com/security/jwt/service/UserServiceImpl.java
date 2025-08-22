package com.security.jwt.service;

import com.security.jwt.config.JwtHelper;
import com.security.jwt.dto.UserRequest;
import com.security.jwt.model.Users;
import com.security.jwt.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService{

    @Autowired
    UserRepository userRepository;

    @Autowired
    ModelMapper modelMapper;

    @Override
    public String login(String email) {
        return JwtHelper.generateToken(email);
    }

    @Override
    public List<Users> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public Users addUser(UserRequest userRequest) {
        Users users = modelMapper.map(userRequest, Users.class);
        return userRepository.save(users);
    }
}
