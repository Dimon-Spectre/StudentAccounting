package com.student.bll.services;

import com.student.bll.interfaces.IStudentRepository;
import com.student.dal.models.AttendanceRecord;
import com.student.dal.models.Student;
import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;

public class StudentService {
    private final IStudentRepository repository;
    private final GradeCalculator gradeCalculator;

    public StudentService(IStudentRepository repository) {
        if (repository == null) {
            throw new IllegalArgumentException("Repository не может быть null");
        }
        this.repository = repository;
        this.gradeCalculator = new GradeCalculator();
    }

    public StudentReport getStudentReport(int studentId) {
        Student student = repository.getById(studentId)
                .orElseThrow(() -> new NoSuchElementException("Студент с ID " + studentId + " не найден"));

        if (!student.isActive()) {
            throw new IllegalStateException("Студент " + student.getFullName() + " отчислен");
        }

        List<Integer> grades = repository.getGradesByStudentId(studentId);
        List<AttendanceRecord> attendance = repository.getAttendanceByStudentId(studentId);

        double averageGrade = 0;
        String letterGrade = "No grades";
        boolean isPassing = false;

        if (!grades.isEmpty()) {
            try {
                averageGrade = gradeCalculator.calculateAverageGrade(grades);
                letterGrade = gradeCalculator.getLetterGrade(averageGrade);
                isPassing = gradeCalculator.isPassing(averageGrade);
            } catch (IllegalStateException e) {
                // Список оценок пуст - оставляем значения по умолчанию
            }
        }

        double attendancePercentage = calculateAttendancePercentage(attendance);
        int unexcusedAbsences = countUnexcusedAbsences(attendance);
        int totalLate = countLate(attendance);

        StudentReport report = new StudentReport();
        report.setStudentId(student.getId());
        report.setFullName(student.getFullName());
        report.setGroupId(student.getGroupId());
        report.setStudentCardNumber(student.getStudentCardNumber());
        report.setEducationForm(student.getEducationForm());
        report.setAverageGrade(averageGrade);
        report.setLetterGrade(letterGrade);
        report.setPassing(isPassing);
        report.setAttendancePercentage(attendancePercentage);
        report.setUnexcusedAbsences(unexcusedAbsences);
        report.setTotalLate(totalLate);
        report.setEligibleForScholarship(student.isEligibleForScholarship(averageGrade));
        report.setGeneratedAt(LocalDateTime.now());

        return report;
    }

    public boolean checkScholarshipEligibility(int studentId) {
        Student student = repository.getById(studentId)
                .orElseThrow(() -> new NoSuchElementException("Студент с ID " + studentId + " не найден"));

        if (!student.isActive()) {
            return false;
        }

        List<Integer> grades = repository.getGradesByStudentId(studentId);

        if (grades.isEmpty()) {
            return false;
        }

        double averageGrade = gradeCalculator.calculateAverageGrade(grades);

        return student.isEligibleForScholarship(averageGrade);
    }

    private double calculateAttendancePercentage(List<AttendanceRecord> attendance) {
        if (attendance.isEmpty()) {
            return 0;
        }
        long presentCount = attendance.stream()
                .filter(a -> "PRESENT".equals(a.getStatus()) || "LATE".equals(a.getStatus()) || "EXCUSED".equals(a.getStatus()))
                .count();
        return (double) presentCount / attendance.size() * 100;
    }

    private int countUnexcusedAbsences(List<AttendanceRecord> attendance) {
        return (int) attendance.stream()
                .filter(a -> "ABSENT".equals(a.getStatus()))
                .filter(a -> a.getReason() == null || a.getReason().isEmpty() || "Без уважительной причины".equals(a.getReason()))
                .count();
    }

    private int countLate(List<AttendanceRecord> attendance) {
        return (int) attendance.stream()
                .filter(a -> "LATE".equals(a.getStatus()))
                .count();
    }
}

