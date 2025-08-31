package com.abd.bank_auth_service.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SignupRequest {
    private String username;
    private String email;
    private String password;
    private String role;  // ADMIN / BRANCH_MANAGER / CUSTOMER
}
