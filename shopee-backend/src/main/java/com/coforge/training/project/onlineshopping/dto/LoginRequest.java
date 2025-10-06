package com.coforge.training.project.onlineshopping.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String emailId;
    private String password;
}