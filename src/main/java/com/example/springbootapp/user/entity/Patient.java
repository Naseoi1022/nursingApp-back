package com.example.springbootapp.user.entity;

import jakarta.persistence.*;                  // Boot 3.x (Boot 2.x면 javax.persistence.* 로 바꿔주세요)
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "patient")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "patient_id")
    private Long patientId;

    @Column(nullable = false, length = 100)
    private String name;

    // DATE
    private LocalDate birthdate;

    // ENUM('M','F') -> 문자열 매핑
    @Enumerated(EnumType.STRING)
    @Column(columnDefinition = "ENUM('M','F')")
    private Gender gender;

    // DATE DEFAULT CURRENT_DATE
    @Column(name = "admission_date")
    private LocalDate admissionDate;

    // guardian_id UNIQUE
    @Column(name = "guardian_id", unique = true)
    private Long guardianId;

    @Column(name = "institution_id")
    private Long institutionId;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    // 성별 enum
    public enum Gender { M, F }
}
