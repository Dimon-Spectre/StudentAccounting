package com.student.bll.models;

import java.time.LocalDate;

/**
 * Запись о посещаемости студента
 *
 * Объяснение полей:
 * - date: дата занятия
 * - lessonName: название предмета/занятия
 * - status: статус посещаемости (из enum AttendanceStatus)
 * - reason: причина отсутствия (для статусов ABSENT или EXCUSED)
 */
public class AttendanceRecord {
    private LocalDate date;
    private String lessonName;
    private AttendanceStatus status;
    private String reason;

    // Конструктор по умолчанию (нужен для некоторых фреймворков)
    public AttendanceRecord() {}

    // Конструктор с параметрами (удобный для создания записи)
    public AttendanceRecord(LocalDate date, String lessonName, AttendanceStatus status, String reason) {
        this.date = date;
        this.lessonName = lessonName;
        this.status = status;
        this.reason = reason;
    }

    // ========== ГЕТТЕРЫ (все public - доступны везде) ==========
    public LocalDate getDate() { return date; }
    public String getLessonName() { return lessonName; }
    public AttendanceStatus getStatus() { return status; }
    public String getReason() { return reason; }

    // ========== СЕТТЕРЫ ==========
    public void setDate(LocalDate date) { this.date = date; }
    public void setLessonName(String lessonName) { this.lessonName = lessonName; }
    public void setStatus(AttendanceStatus status) { this.status = status; }
    public void setReason(String reason) { this.reason = reason; }
}