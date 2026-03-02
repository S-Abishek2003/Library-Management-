package com.app.dto;

import java.util.UUID;

import com.app.enums.Role;

import lombok.Data;

@Data
public class RegisterRequest {
    private String name;
    private String email;
    private String password;
    private Role role;
    private UUID libraryId;
}
