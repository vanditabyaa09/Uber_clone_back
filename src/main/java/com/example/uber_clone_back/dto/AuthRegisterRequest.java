package com.example.uber_clone_back.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AuthRegisterRequest {

    @NotBlank
    @Size(min = 3, message = "Username must be at least 3 chars")
    private String username;

    @NotBlank
    @Size(min = 4, message = "Password must be at least 4 chars")
    private String password;

    @NotBlank(message = "Role is required")
    // Expect "ROLE_USER" or "ROLE_DRIVER"
    private String role;
}