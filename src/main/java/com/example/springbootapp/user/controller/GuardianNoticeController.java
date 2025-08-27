package com.example.springbootapp.user.controller;

import com.example.springbootapp.user.dto.notice.NoticeResp;
import com.example.springbootapp.user.service.NoticeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/guardian/notices")
@RequiredArgsConstructor
public class GuardianNoticeController {

    private final NoticeService noticeService;

    // 보호자용: 공지사항 목록 조회
    @GetMapping
    public ResponseEntity<List<NoticeResp>> getNotices(@RequestParam Long guardianId) {
        List<NoticeResp> notices = noticeService.listForGuardian(guardianId);
        return ResponseEntity.ok(notices);
    }

    // 보호자용: 공지사항 상세 조회
    @GetMapping("/{id}")
    public ResponseEntity<NoticeResp> getNotice(@PathVariable Long id) {
        NoticeResp notice = noticeService.getNotice(id);
        return ResponseEntity.ok(notice);
    }
}


