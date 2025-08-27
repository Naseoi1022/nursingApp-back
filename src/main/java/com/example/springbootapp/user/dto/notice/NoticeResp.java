package com.example.springbootapp.user.dto.notice;

import com.example.springbootapp.user.entity.Notice;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NoticeResp {
    private Long id;
    private String title;
    private String content;
    private String targetType;
    private Long institutionId;
    private LocalDateTime createdAt;

    public static NoticeResp from(Notice n) {
        return NoticeResp.builder()
                .id(n.getId())
                .title(n.getTitle())
                .content(n.getContent())
                .targetType(n.getTargetType().name())
                .institutionId(n.getInstitutionId())
                .createdAt(n.getCreatedAt())
                .build();
    }
}
