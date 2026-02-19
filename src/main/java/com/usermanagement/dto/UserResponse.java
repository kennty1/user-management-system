package com.usermanagement.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class UserResponse {

    private Long id;
    private String username;
    private String email;
    private String firstName;
    private String lastName;
    private String role;        // Single role as String
    private boolean enabled;
    private String ProfilePicture;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;


}