package com.ansimyoyang.controller;

import com.ansimyoyang.domain.Institution;
import com.ansimyoyang.repository.InstitutionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/institutions")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // front 연동을 위한 CORS 설정
public class InstitutionController {

    private final InstitutionRepository institutionRepository;

    // 모든 요양원 목록 조회 (FindCareCenterFragment용)
    @GetMapping
    public List<Institution> getAllInstitutions() { 
        return institutionRepository.findAll(); 
    }

    // 특정 요양원 상세 정보 조회 (CareCenterInfoFragment용)
    @GetMapping("/{institutionId}")
    public Institution getInstitutionById(@PathVariable Long institutionId) {
        return institutionRepository.findById(institutionId)
                .orElseThrow(() -> new IllegalArgumentException("요양원을 찾을 수 없습니다: " + institutionId));
    }

    // 요양원 등록
    @PostMapping
    public Institution createInstitution(@RequestBody Institution institution) { 
        return institutionRepository.save(institution); 
    }

    // 요양원 정보 수정
    @PutMapping("/{institutionId}")
    public Institution updateInstitution(@PathVariable Long institutionId, @RequestBody Institution institution) {
        if (!institutionRepository.existsById(institutionId)) {
            throw new IllegalArgumentException("요양원을 찾을 수 없습니다: " + institutionId);
        }
        institution.setInstitutionId(institutionId);
        return institutionRepository.save(institution);
    }
}

