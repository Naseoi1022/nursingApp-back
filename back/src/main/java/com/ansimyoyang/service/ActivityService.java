package com.ansimyoyang.service;

import com.ansimyoyang.domain.Activity;
import com.ansimyoyang.domain.Caregiver;
import com.ansimyoyang.domain.Patient;
import com.ansimyoyang.domain.dto.ActivityDto;
import com.ansimyoyang.repository.ActivityRepository;
import com.ansimyoyang.repository.CaregiverRepository;
import com.ansimyoyang.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;   // ★ 이 import 꼭 필요
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ActivityService {

    private final ActivityRepository activityRepository;
    private final PatientRepository patientRepository;
    private final CaregiverRepository caregiverRepository;

    public Activity create(ActivityDto dto) {
        Patient patient = patientRepository.findById(dto.getPatientId())
                .orElseThrow(() -> new IllegalArgumentException("환자 없음: " + dto.getPatientId()));
        Caregiver caregiver = caregiverRepository.findById(dto.getCaregiverId())
                .orElseThrow(() -> new IllegalArgumentException("요양보호사 없음: " + dto.getCaregiverId()));

        Activity activity = Activity.builder()
                .patient(patient)
                .caregiver(caregiver)
                .type(dto.getType())
                .description(dto.getDescription())
                .photoUrl(dto.getPhotoUrl())
                .activityTime(dto.getActivityTimeAsLocalDateTime()) // String을 LocalDateTime으로 변환
                .createdAt(LocalDateTime.now())
                .build();

        return activityRepository.save(activity);
    }

    // ★ 컨트롤러 호환용 별칭
    public Activity save(ActivityDto dto) { return create(dto); }
    
    // 전체 활동 기록 조회
    @Transactional(readOnly = true)
    public List<Activity> getAllActivities() {
        return activityRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Activity> getByPatient(Long patientId) {
        // ★ Pageable.unpaged()로 호출하고 Page의 content만 꺼냄
        return activityRepository
                .findByPatient_PatientIdOrderByActivityTimeDesc(patientId, Pageable.unpaged())
                .getContent();
    }
    
    @Transactional(readOnly = true)
    public List<Activity> getActivitiesByPatient(Long patientId) {
        return activityRepository
                .findByPatient_PatientIdOrderByActivityTimeDesc(patientId, Pageable.unpaged())
                .getContent();
    }

    // 활동 타입별 조회 (급여, 활동프로그램 등)
    @Transactional(readOnly = true)
    public List<Activity> getActivitiesByType(Long patientId, String type) {
        return activityRepository
                .findByPatient_PatientIdAndTypeContainingIgnoreCaseOrderByActivityTimeDesc(patientId, type, Pageable.unpaged())
                .getContent();
    }

    // 최근 활동 기록 조회 (GuardianPatientDetailFragment의 최근 사진 섹션용)
    @Transactional(readOnly = true)
    public List<Activity> getRecentActivities(Long patientId, int limit) {
        return activityRepository
                .findByPatient_PatientIdOrderByActivityTimeDesc(patientId, Pageable.ofSize(limit))
                .getContent();
    }
}
