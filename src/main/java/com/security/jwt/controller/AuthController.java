package com.security.jwt.controller;

import com.security.jwt.dto.DataResponse;
import com.security.jwt.dto.LoginRequest;
import com.security.jwt.dto.Response;
import com.security.jwt.service.UserService;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.authentication.AuthenticationManager;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final UserService userService;

    public AuthController(AuthenticationManager authenticationManager, UserService userService) {
        this.authenticationManager = authenticationManager;
        this.userService = userService;
    }

    @PostMapping("/login")
    public DataResponse<String> login(@RequestBody LoginRequest loginRequest) {
        DataResponse<String> dataResponse = new DataResponse<>();
        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword()));
            dataResponse.setData(userService.login(loginRequest.getEmail()));
        } catch (Exception e) {
            e.printStackTrace();
            dataResponse.setStatus(Response.getErrorResponse(e.getMessage()));
        }
        return dataResponse;
    }
}
