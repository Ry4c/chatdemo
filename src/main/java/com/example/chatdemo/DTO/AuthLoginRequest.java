package com.example.chatdemo.DTO;

import lombok.Data;

@Data
public class AuthLoginRequest {
    private String username;
    private String password;
}
