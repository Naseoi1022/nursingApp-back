package com.example.coderelief.models;

import java.util.Date;

/**
 * 공지사항 모델 클래스
 * DB 스키마 notice 테이블과 매핑
 */
public class Notice {
    private Long noticeId;
    private String title;
    private String content;
    private String priority;
    private String photoUrl;
    private boolean isPersonal;
    private Date createdAt;
    private Date updatedAt;

    // 기본 생성자
    public Notice() {}

    // 전체 필드 생성자
    public Notice(Long noticeId, String title, String content, String priority, 
                  String photoUrl, boolean isPersonal, Date createdAt, Date updatedAt) {
        this.noticeId = noticeId;
        this.title = title;
        this.content = content;
        this.priority = priority;
        this.photoUrl = photoUrl;
        this.isPersonal = isPersonal;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // Getters and Setters
    public Long getNoticeId() {
        return noticeId;
    }

    public void setNoticeId(Long noticeId) {
        this.noticeId = noticeId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getPhotoUrl() {
        return photoUrl;
    }

    public void setPhotoUrl(String photoUrl) {
        this.photoUrl = photoUrl;
    }

    public boolean isPersonal() {
        return isPersonal;
    }

    public void setPersonal(boolean personal) {
        isPersonal = personal;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Date getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Override
    public String toString() {
        return "Notice{" +
                "noticeId=" + noticeId +
                ", title='" + title + '\'' +
                ", content='" + content + '\'' +
                ", priority='" + priority + '\'' +
                ", isPersonal=" + isPersonal +
                ", createdAt=" + createdAt +
                '}';
    }
}
