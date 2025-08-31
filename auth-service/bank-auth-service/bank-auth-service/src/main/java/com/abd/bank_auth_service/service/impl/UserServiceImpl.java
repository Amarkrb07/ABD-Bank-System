package com.abd.bank_auth_service.service.impl;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.abd.bank_auth_service.entity.AbdUser;
import com.abd.bank_auth_service.entity.Role;
import com.abd.bank_auth_service.exception.UserNotFoundException;
import com.abd.bank_auth_service.exception.RoleNotFoundException;
import com.abd.bank_auth_service.repository.RoleRepository;
import com.abd.bank_auth_service.repository.UserRepository;
import com.abd.bank_auth_service.service.UserService;

import java.util.HashSet;
import java.util.Set;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository,
                           RoleRepository roleRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public AbdUser registerUser(AbdUser user, String roleName) {
        // Encrypt password
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // Role fetch karo (❌ RuntimeException → ✅ RoleNotFoundException)
        Role role = roleRepository.findByName(roleName)
                .orElseThrow(() -> new RoleNotFoundException("Role not found: " + roleName));

        // Roles assign karo
        Set<Role> roles = new HashSet<>();
        roles.add(role);
        user.setRoles(roles);

        // User save karo
        return userRepository.save(user);
    }

    @Override
    public AbdUser findByUsername(String username) {
        // ❌ RuntimeException → ✅ UserNotFoundException
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException("User not found with username: " + username));
    }
}
