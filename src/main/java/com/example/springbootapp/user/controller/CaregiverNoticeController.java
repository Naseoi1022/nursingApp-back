package com.example.springbootapp.user.controller;

import com.example.springbootapp.user.dto.notice.NoticeCreateReq;
import com.example.springbootapp.user.dto.notice.NoticeResp;
import com.example.springbootapp.user.service.NoticeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import com.example.springbootapp.user.dto.notice.NoticeUpdateReq;

@RestController
@RequestMapping("/api/caregiver/notices")
@RequiredArgsConstructor
public class CaregiverNoticeController {

    private final NoticeService noticeService;

    // 요양원 직원용: 공지사항 목록 조회
    @GetMapping
    public ResponseEntity<List<NoticeResp>> getNotices(@RequestParam Long institutionId) {
        List<NoticeResp> notices = noticeService.listForCaregiver(institutionId);
        return ResponseEntity.ok(notices);
    }

    // 요양원 직원용: 공지사항 생성
    @PostMapping
    public ResponseEntity<NoticeResp> createNotice(@RequestBody NoticeCreateReq request) {
        NoticeResp createdNotice = noticeService.createNotice(request);
        return ResponseEntity.ok(createdNotice);
    }

    // 요양원 직원용: 공지사항 삭제
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNotice(@PathVariable Long id) {
        noticeService.deleteNotice(id);
        return ResponseEntity.ok().build();
    }

    // 요양원 직원용: 공지사항 수정
    @PutMapping("/{id}")
    public ResponseEntity<NoticeResp> updateNotice(@PathVariable Long id, @RequestBody NoticeUpdateReq request) {
        NoticeResp updatedNotice = noticeService.updateNotice(id, request);
        return ResponseEntity.ok(updatedNotice);
    }

    // 요양원 직원용: 공지사항 상세 조회
    @GetMapping("/{id}")
    public ResponseEntity<NoticeResp> getNotice(@PathVariable Long id) {
        NoticeResp notice = noticeService.getNotice(id);
        return ResponseEntity.ok(notice);
    }
}
