package com.usermanagement.dto;

import lombok.Data;

@Data
public class CreateUserRequest {

    private String username;
    private String email;
    private String password;
    private String firstName;
    private String lastName;
    private String role; // Optional - defaults to ROLE_USER if not provided
}