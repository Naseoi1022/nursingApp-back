package com.ansimyoyang.controller;

import com.ansimyoyang.domain.Patient;
import com.ansimyoyang.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // front 연동을 위한 CORS 설정
@Slf4j
public class PatientController {

    private final PatientRepository patientRepository;

    // 전체 환자 목록 조회
    @GetMapping("")
    public List<Patient> getAllPatients() {
        log.info("전체 환자 목록 조회 요청");
        List<Patient> patients = patientRepository.findAll();
        log.info("조회된 환자 수: {}", patients.size());
        return patients;
    }

    // 기관별 환자 목록 조회 (요양보호사용)
    @GetMapping("/institution/{institutionId}")
    public List<Patient> getPatientsByInstitution(@PathVariable Long institutionId) {
        log.info("기관별 환자 목록 조회 요청: institutionId = {}", institutionId);
        List<Patient> patients = patientRepository.findByInstitution_InstitutionIdOrderByName(institutionId);
        log.info("조회된 환자 수: {}", patients.size());
        
        // 각 환자 정보 로깅
        for (Patient patient : patients) {
            log.info("환자: ID={}, 이름={}, 나이={}, 방호실={}, 요양등급={}", 
                patient.getPatientId(), 
                patient.getName(), 
                patient.getAge(), 
                patient.getRoomNumber(), 
                patient.getCareLevel());
        }
        
        return patients;
    }

    // 보호자별 환자 정보 조회
    @GetMapping("/guardian/{guardianId}")
    public Patient getPatientByGuardian(@PathVariable Long guardianId) {
        log.info("보호자별 환자 정보 조회 요청: guardianId = {}", guardianId);
        Patient patient = patientRepository.findByGuardian_GuardianId(guardianId);
        if (patient != null) {
            log.info("조회된 환자: ID={}, 이름={}", patient.getPatientId(), patient.getName());
        } else {
            log.warn("보호자 ID {}에 해당하는 환자를 찾을 수 없음", guardianId);
        }
        return patient;
    }

    // 요양보호사가 담당하는 환자 목록
    @GetMapping("/caregiver/{caregiverId}")
    public List<Patient> getPatientsByCaregiver(@PathVariable Long caregiverId) {
        log.info("요양보호사별 환자 목록 조회 요청: caregiverId = {}", caregiverId);
        List<Patient> patients = patientRepository.findByCaregiverId(caregiverId);
        log.info("조회된 환자 수: {}", patients.size());
        return patients;
    }

    // 환자 상세 정보 조회
    @GetMapping("/{patientId}")
    public Patient getPatientById(@PathVariable Long patientId) {
        log.info("환자 상세 정보 조회 요청: patientId = {}", patientId);
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new IllegalArgumentException("환자를 찾을 수 없습니다: " + patientId));
        log.info("조회된 환자: ID={}, 이름={}", patient.getPatientId(), patient.getName());
        return patient;
    }
}
