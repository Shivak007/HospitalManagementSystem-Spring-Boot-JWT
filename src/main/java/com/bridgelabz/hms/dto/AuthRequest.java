package com.bridgelabz.hms.dto;

import lombok.*;

@Getter @Setter
public class AuthRequest {
    private String name;
    private String email;
    private String password;
}