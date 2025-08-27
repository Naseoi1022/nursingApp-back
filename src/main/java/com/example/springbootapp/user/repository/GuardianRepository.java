package com.example.springbootapp.user.repository;

import com.example.springbootapp.user.entity.Guardian;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GuardianRepository extends JpaRepository<Guardian, Long> {
    boolean existsByPhone(String phone);
}
