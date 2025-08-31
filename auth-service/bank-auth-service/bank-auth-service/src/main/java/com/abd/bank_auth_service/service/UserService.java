package com.abd.bank_auth_service.service;

import com.abd.bank_auth_service.entity.AbdUser;

public interface UserService {
    AbdUser registerUser(AbdUser user, String roleName);  // New user register karne ke liye
    AbdUser findByUsername(String username);           // User fetch karne ke liye
}
