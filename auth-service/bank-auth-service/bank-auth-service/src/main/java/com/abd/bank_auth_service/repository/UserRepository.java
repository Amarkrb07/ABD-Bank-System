package com.abd.bank_auth_service.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.abd.bank_auth_service.entity.AbdUser;

import java.util.Optional;

public interface UserRepository extends JpaRepository<AbdUser, Long> {
    Optional<AbdUser> findByUsername(String username);
    Boolean existsByUsername(String username);
    Boolean existsByEmail(String email);
}
