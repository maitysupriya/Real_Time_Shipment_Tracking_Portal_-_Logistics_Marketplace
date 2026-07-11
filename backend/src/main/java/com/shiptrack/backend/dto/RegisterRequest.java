package com.shiptrack.backend.dto;

import com.shiptrack.backend.entity.Role;

import lombok.Data;

@Data
public class RegisterRequest {

    private String name;
    private String email;
    private String password;
    private Role role;
}