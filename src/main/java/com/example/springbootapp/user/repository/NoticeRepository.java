package com.example.springbootapp.user.repository;

import com.example.springbootapp.user.entity.Notice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NoticeRepository extends JpaRepository<Notice, Long> {
    
    // 기존 메서드
    List<Notice> findByInstitutionIdOrderByCreatedAtDesc(Long institutionId);
    
    // 새로운 메서드: 공지대상별 조회
    List<Notice> findByInstitutionIdAndTargetTypeOrderByCreatedAtDesc(Long institutionId, Notice.TargetType targetType);
    
    // 전체 공지사항 조회 (전체 + 직원)
    @Query("SELECT n FROM Notice n WHERE n.institutionId = :institutionId ORDER BY n.createdAt DESC")
    List<Notice> findAllByInstitutionIdOrderByCreatedAtDesc(@Param("institutionId") Long institutionId);
}

