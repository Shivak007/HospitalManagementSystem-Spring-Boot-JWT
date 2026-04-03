package com.bridgelabz.hms.dto;

import lombok.*;

@AllArgsConstructor
@Getter
public class AuthResponse {
    private String token;
    private String message;
}