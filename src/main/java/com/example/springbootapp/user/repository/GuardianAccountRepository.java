package com.example.springbootapp.user.repository;

import com.example.springbootapp.user.entity.GuardianAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface GuardianAccountRepository extends JpaRepository<GuardianAccount, Long> {
    Optional<GuardianAccount> findByUsername(String username);
}
