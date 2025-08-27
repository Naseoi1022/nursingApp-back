package com.example.springbootapp.user.dto.notice;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NoticeCreateReq {
    private String title;
    private String content;
    private String targetType;
    private Long institutionId;
}

