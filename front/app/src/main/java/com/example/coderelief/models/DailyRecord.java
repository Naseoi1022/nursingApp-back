package com.example.coderelief.models;

import java.util.Date;

/**
 * 데일리 기록 모델 클래스
 * DB 스키마 daily_record 테이블과 매핑
 */
public class DailyRecord {
    private Long recordId;
    private Long patientId;
    private Long caregiverId;
    private Date recordDate;
    private String timeSlot; // BREAKFAST, LUNCH, DINNER
    private String meal; // GOOD, NORMAL, BAD
    private String healthCondition; // GOOD, NORMAL, BAD
    private boolean medicationTaken;
    private String notes;
    private Date createdAt;

    // 기본 생성자
    public DailyRecord() {}

    // 전체 필드 생성자
    public DailyRecord(Long recordId, Long patientId, Long caregiverId, Date recordDate,
                      String timeSlot, String meal, String healthCondition, 
                      boolean medicationTaken, String notes, Date createdAt) {
        this.recordId = recordId;
        this.patientId = patientId;
        this.caregiverId = caregiverId;
        this.recordDate = recordDate;
        this.timeSlot = timeSlot;
        this.meal = meal;
        this.healthCondition = healthCondition;
        this.medicationTaken = medicationTaken;
        this.notes = notes;
        this.createdAt = createdAt;
    }

    // Getters and Setters
    public Long getRecordId() {
        return recordId;
    }

    public void setRecordId(Long recordId) {
        this.recordId = recordId;
    }

    public Long getPatientId() {
        return patientId;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }

    public Long getCaregiverId() {
        return caregiverId;
    }

    public void setCaregiverId(Long caregiverId) {
        this.caregiverId = caregiverId;
    }

    public Date getRecordDate() {
        return recordDate;
    }

    public void setRecordDate(Date recordDate) {
        this.recordDate = recordDate;
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    public void setTimeSlot(String timeSlot) {
        this.timeSlot = timeSlot;
    }

    public String getMeal() {
        return meal;
    }

    public void setMeal(String meal) {
        this.meal = meal;
    }

    public String getHealthCondition() {
        return healthCondition;
    }

    public void setHealthCondition(String healthCondition) {
        this.healthCondition = healthCondition;
    }

    public boolean isMedicationTaken() {
        return medicationTaken;
    }

    public void setMedicationTaken(boolean medicationTaken) {
        this.medicationTaken = medicationTaken;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "DailyRecord{" +
                "recordId=" + recordId +
                ", patientId=" + patientId +
                ", timeSlot='" + timeSlot + '\'' +
                ", meal='" + meal + '\'' +
                ", healthCondition='" + healthCondition + '\'' +
                ", medicationTaken=" + medicationTaken +
                ", notes='" + notes + '\'' +
                '}';
    }
}
