package com.example.springbootapp.user.service;

import com.example.springbootapp.user.dto.notice.NoticeCreateReq;
import com.example.springbootapp.user.dto.notice.NoticeResp;
import com.example.springbootapp.user.dto.notice.NoticeUpdateReq;
import com.example.springbootapp.user.entity.Notice;
import com.example.springbootapp.user.repository.NoticeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NoticeService {

    private final NoticeRepository noticeRepository;

    // 요양원 직원용: 기관 공지사항 조회
    public List<NoticeResp> listForCaregiver(Long institutionId) {
        System.out.println("=== 요양원 공지사항 조회 시작 ===");
        System.out.println("기관 ID: " + institutionId);
        
        // 요양원 직원은 전체 공지사항을 볼 수 있음 (전체 + 직원)
        List<Notice> notices = noticeRepository.findAllByInstitutionIdOrderByCreatedAtDesc(institutionId);
        System.out.println("조회된 공지사항 수: " + notices.size());
        
        List<NoticeResp> result = notices.stream()
                .map(NoticeResp::from)
                .collect(Collectors.toList());
        
        System.out.println("=== 요양원 공지사항 조회 완료 ===");
        return result;
    }

    // 보호자용: 기관 공지사항 조회 (환자 연결 없이도 가능)
    public List<NoticeResp> listForGuardian(Long guardianId) {
        System.out.println("=== 보호자 공지사항 조회 시작 ===");
        System.out.println("보호자 ID: " + guardianId);
        
        // 임시로 기관 ID 1의 공지사항을 조회 (실제로는 보호자가 선택한 기관 또는 기본 기관)
        Long institutionId = 1L; // TODO: 보호자가 선택한 기관 ID 사용
        
        System.out.println("조회할 기관 ID: " + institutionId);
        
        // 보호자는 '전체' 공지사항만 볼 수 있음
        List<Notice> notices = noticeRepository.findByInstitutionIdAndTargetTypeOrderByCreatedAtDesc(institutionId, Notice.TargetType.all);
        System.out.println("조회된 공지사항 수: " + notices.size());
        
        List<NoticeResp> result = notices.stream()
                .map(NoticeResp::from)
                .collect(Collectors.toList());
        
        System.out.println("=== 보호자 공지사항 조회 완료 ===");
        return result;
    }

    // 공지사항 생성 (요양원 전용)
    public NoticeResp createNotice(NoticeCreateReq request) {
        System.out.println("=== 공지사항 생성 시작 ===");
        System.out.println("제목: " + request.getTitle());
        System.out.println("내용: " + request.getContent());
        System.out.println("공지대상: " + request.getTargetType());
        System.out.println("기관 ID: " + request.getInstitutionId());
        
        Notice.TargetType targetType = Notice.TargetType.all; // 기본값
        if ("staff".equals(request.getTargetType())) {
            targetType = Notice.TargetType.staff;
        }
        
        Notice notice = Notice.builder()
                .title(request.getTitle())
                .content(request.getContent())
                .targetType(targetType)
                .institutionId(request.getInstitutionId())
                .build();
        
        Notice savedNotice = noticeRepository.save(notice);
        System.out.println("생성된 공지사항 ID: " + savedNotice.getId());
        System.out.println("=== 공지사항 생성 완료 ===");
        
        return NoticeResp.from(savedNotice);
    }

    // 공지사항 삭제 (요양원 전용)
    public void deleteNotice(Long noticeId) {
        System.out.println("=== 공지사항 삭제 시작 ===");
        System.out.println("삭제할 공지사항 ID: " + noticeId);
        
        Notice notice = noticeRepository.findById(noticeId)
                .orElseThrow(() -> new RuntimeException("공지사항을 찾을 수 없습니다."));
        
        noticeRepository.delete(notice);
        System.out.println("공지사항 삭제 완료: " + noticeId);
        System.out.println("=== 공지사항 삭제 완료 ===");
    }

    // 공지사항 상세 조회
    public NoticeResp getNotice(Long noticeId) {
        Notice notice = noticeRepository.findById(noticeId)
                .orElseThrow(() -> new RuntimeException("공지사항을 찾을 수 없습니다."));
        return NoticeResp.from(notice);
    }

    // 공지사항 수정 (요양원 전용)
    public NoticeResp updateNotice(Long noticeId, NoticeUpdateReq request) {
        System.out.println("=== 공지사항 수정 시작 ===");
        System.out.println("수정할 공지사항 ID: " + noticeId);
        System.out.println("새 제목: " + request.getTitle());
        System.out.println("새 내용: " + request.getContent());
        
        Notice notice = noticeRepository.findById(noticeId)
                .orElseThrow(() -> new RuntimeException("공지사항을 찾을 수 없습니다."));
        
        notice.setTitle(request.getTitle());
        notice.setContent(request.getContent());
        
        Notice updatedNotice = noticeRepository.save(notice);
        System.out.println("공지사항 수정 완료: " + noticeId);
        System.out.println("=== 공지사항 수정 완료 ===");
        
        return NoticeResp.from(updatedNotice);
    }
}
