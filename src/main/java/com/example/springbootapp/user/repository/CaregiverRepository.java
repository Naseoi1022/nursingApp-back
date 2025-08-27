package com.example.springbootapp.user.repository;

import com.example.springbootapp.user.entity.Caregiver;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CaregiverRepository extends JpaRepository<Caregiver, Long> {
    Optional<Caregiver> findByStaffCode(String staffCode);
    boolean existsByPhone(String phone);
}
