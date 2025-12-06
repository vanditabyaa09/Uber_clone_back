package com.example.uber_clone_back.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AuthLoginRequest {


    @NotBlank
    private String username;

    @NotBlank
    private String password;
}