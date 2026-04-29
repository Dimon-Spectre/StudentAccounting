package com.student.bll.models;

/**
 * Статус посещаемости
 *
 * Объяснение значений:
 * - PRESENT   - студент присутствовал на занятии
 * - ABSENT    - студент отсутствовал (неуважительная причина)
 * - LATE      - студент опоздал
 * - EXCUSED   - студент отсутствовал по уважительной причине (справка)
 */
public enum AttendanceStatus {
    PRESENT,
    ABSENT,
    LATE,
    EXCUSED
}