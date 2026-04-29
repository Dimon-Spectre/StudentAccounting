package com.student.bll.services;

import com.student.bll.models.AttendanceRecord;
import com.student.bll.models.AttendanceStatus;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Трекер посещаемости студентов
 *
 * Объяснение:
 * - records: внутренний список всех записей о посещаемости
 * - markAttendance: добавить новую запись
 * - getAttendancePercentage: процент посещаемости (присутствие + опоздания + уважительные причины)
 * - getAbsenceCount: количество пропусков (с опцией только неуважительных)
 * - getLateCount: количество опозданий
 */
public class AttendanceTracker {
    private final List<AttendanceRecord> records = new ArrayList<>();

    /**
     * Отметить посещаемость
     * @param date дата занятия
     * @param lessonName название занятия
     * @param status статус (PRESENT/ABSENT/LATE/EXCUSED)
     * @param reason причина (для ABSENT или EXCUSED)
     */
    public void markAttendance(LocalDate date, String lessonName, AttendanceStatus status, String reason) {
        // Валидация: дата не может быть в будущем
        if (date.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Дата занятия не может быть в будущем");
        }

        // Валидация: название занятия не может быть пустым
        if (lessonName == null || lessonName.trim().isEmpty()) {
            throw new IllegalArgumentException("Название занятия не может быть пустым");
        }

        // Для отсутствия без причины - добавляем стандартную причину
        if (status == AttendanceStatus.ABSENT && (reason == null || reason.trim().isEmpty())) {
            reason = "Без уважительной причины";
        }

        records.add(new AttendanceRecord(date, lessonName, status, reason));
    }

    /**
     * Получение процента посещаемости
     * Формула: (присутствия + опоздания + уважительные причины) / всего занятий * 100
     */
    public double getAttendancePercentage() {
        if (records.isEmpty()) {
            return 0;
        }

        // Подсчёт с использованием Stream API (функциональное программирование)
        long presentCount = records.stream()
                .filter(r -> r.getStatus() == AttendanceStatus.PRESENT)
                .count();

        long excusedCount = records.stream()
                .filter(r -> r.getStatus() == AttendanceStatus.EXCUSED)
                .count();

        long lateCount = records.stream()
                .filter(r -> r.getStatus() == AttendanceStatus.LATE)
                .count();

        long effectivePresent = presentCount + excusedCount + lateCount;

        return (double) effectivePresent / records.size() * 100;
    }

    /**
     * Получение количества пропусков
     * @param countUnexcusedOnly true - только неуважительные, false - все пропуски
     */
    public int getAbsenceCount(boolean countUnexcusedOnly) {
        if (countUnexcusedOnly) {
            // Только пропуски без уважительной причины
            return (int) records.stream()
                    .filter(r -> r.getStatus() == AttendanceStatus.ABSENT)
                    .filter(r -> r.getReason() == null || r.getReason().equals("Без уважительной причины"))
                    .count();
        }
        // Все пропуски (включая по уважительной причине)
        return (int) records.stream()
                .filter(r -> r.getStatus() == AttendanceStatus.ABSENT)
                .count();
    }

    /** Получение количества опозданий */
    public int getLateCount() {
        return (int) records.stream()
                .filter(r -> r.getStatus() == AttendanceStatus.LATE)
                .count();
    }

    /** Получение копии всех записей (не оригинал - защита от изменений) */
    public List<AttendanceRecord> getAllRecords() {
        return new ArrayList<>(records);
    }

    /** Очистка всех записей (для переиспользования трекера) */
    public void clearRecords() {
        records.clear();
    }
}