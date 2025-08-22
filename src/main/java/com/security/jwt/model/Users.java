package com.security.jwt.model;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Document("/user")
@NoArgsConstructor
@Data
public class Users {

    @Id
    String id;
    String firstName;
    String lastName;
    @Getter
    String email;
    String password;
    int age;

    Date createdDate = new Date();

}
