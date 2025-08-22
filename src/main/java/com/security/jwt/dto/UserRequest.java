package com.security.jwt.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
public class UserRequest {

    String firstName;
    String lastName;
    String email;
    int age;

}
