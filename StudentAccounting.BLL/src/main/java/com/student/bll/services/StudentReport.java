package com.student.bll.services;

import java.time.LocalDateTime;

/**
 * Отчёт о студенте
 */
public class StudentReport {  // ← ДОБАВИТЬ public
    private int studentId;
    private String fullName;
    private int groupId;
    private String studentCardNumber;
    private String educationForm;
    private double averageGrade;
    private String letterGrade;
    private boolean isPassing;
    private double attendancePercentage;
    private int unexcusedAbsences;
    private int totalLate;
    private boolean isEligibleForScholarship;
    private LocalDateTime generatedAt;

    // Геттеры
    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public int getGroupId() { return groupId; }
    public void setGroupId(int groupId) { this.groupId = groupId; }

    public String getStudentCardNumber() { return studentCardNumber; }
    public void setStudentCardNumber(String studentCardNumber) { this.studentCardNumber = studentCardNumber; }

    public String getEducationForm() { return educationForm; }
    public void setEducationForm(String educationForm) { this.educationForm = educationForm; }

    public double getAverageGrade() { return averageGrade; }
    public void setAverageGrade(double averageGrade) { this.averageGrade = averageGrade; }

    public String getLetterGrade() { return letterGrade; }
    public void setLetterGrade(String letterGrade) { this.letterGrade = letterGrade; }

    public boolean isPassing() { return isPassing; }
    public void setPassing(boolean passing) { isPassing = passing; }

    public double getAttendancePercentage() { return attendancePercentage; }
    public void setAttendancePercentage(double attendancePercentage) { this.attendancePercentage = attendancePercentage; }

    public int getUnexcusedAbsences() { return unexcusedAbsences; }
    public void setUnexcusedAbsences(int unexcusedAbsences) { this.unexcusedAbsences = unexcusedAbsences; }

    public int getTotalLate() { return totalLate; }
    public void setTotalLate(int totalLate) { this.totalLate = totalLate; }

    public boolean isEligibleForScholarship() { return isEligibleForScholarship; }
    public void setEligibleForScholarship(boolean eligibleForScholarship) { isEligibleForScholarship = eligibleForScholarship; }

    public LocalDateTime getGeneratedAt() { return generatedAt; }
    public void setGeneratedAt(LocalDateTime generatedAt) { this.generatedAt = generatedAt; }
}