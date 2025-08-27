package com.example.springbootapp.api.guardian.dto;

public record GuardianHomeDto(
        Long patientId,
        String patientName,
        Long institutionId,
        String institutionName
) {}
