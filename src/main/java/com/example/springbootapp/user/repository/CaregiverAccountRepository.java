package com.example.springbootapp.user.repository;

import com.example.springbootapp.user.entity.CaregiverAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CaregiverAccountRepository extends JpaRepository<CaregiverAccount, Long> {
    Optional<CaregiverAccount> findByUsername(String username);
}
