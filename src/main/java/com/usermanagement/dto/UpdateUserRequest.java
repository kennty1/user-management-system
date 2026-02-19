package com.usermanagement.dto;

import lombok.Data;

@Data
public class UpdateUserRequest {

    private String email;
    private String firstName;
    private String lastName;
    private String password;
    private String role; // Optional - only update if provided
}