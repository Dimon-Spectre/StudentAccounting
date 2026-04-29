package com.student.dal.models;

import java.time.LocalDate;

public class AttendanceRecord {
    private LocalDate date;
    private String lessonName;
    private String status;
    private String reason;

    public AttendanceRecord() {}

    public AttendanceRecord(LocalDate date, String lessonName, String status, String reason) {
        this.date = date;
        this.lessonName = lessonName;
        this.status = status;
        this.reason = reason;
    }

    // Геттеры
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getLessonName() { return lessonName; }
    public void setLessonName(String lessonName) { this.lessonName = lessonName; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
}