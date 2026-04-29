package com.student.dal.models;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Student {
    private int id;
    private String firstName;
    private String lastName;
    private String patronymic;
    private String studentCardNumber;
    private LocalDate enrollmentDate;
    private String educationForm;
    private int groupId;
    private boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Student(int id, String firstName, String lastName, String patronymic,
                   String studentCardNumber, LocalDate enrollmentDate, String educationForm, int groupId) {

        if (id <= 0) {
            throw new IllegalArgumentException("Id студента должен быть положительным");
        }
        if (firstName == null || firstName.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя не может быть пустым");
        }
        if (lastName == null || lastName.trim().isEmpty()) {
            throw new IllegalArgumentException("Фамилия не может быть пустой");
        }
        if (studentCardNumber == null || studentCardNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Номер студенческого билета не может быть пустым");
        }
        if (enrollmentDate != null && enrollmentDate.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Дата зачисления не может быть в будущем");
        }
        if (educationForm == null || educationForm.trim().isEmpty()) {
            throw new IllegalArgumentException("Форма обучения не указана");
        }
        if (groupId <= 0) {
            throw new IllegalArgumentException("Id группы должен быть положительным");
        }

        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.patronymic = patronymic != null ? patronymic : "";
        this.studentCardNumber = studentCardNumber;
        this.enrollmentDate = enrollmentDate != null ? enrollmentDate : LocalDate.now();
        this.educationForm = educationForm;
        this.groupId = groupId;
        this.isActive = true;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    // Геттеры
    public int getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getPatronymic() { return patronymic; }
    public String getStudentCardNumber() { return studentCardNumber; }
    public LocalDate getEnrollmentDate() { return enrollmentDate; }
    public String getEducationForm() { return educationForm; }
    public int getGroupId() { return groupId; }
    public boolean isActive() { return isActive; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }

    public String getFullName() {
        return patronymic.isEmpty()
                ? lastName + " " + firstName
                : lastName + " " + firstName + " " + patronymic;
    }

    public void deactivate() {
        this.isActive = false;
        this.updatedAt = LocalDateTime.now();
    }

    public void reactivate() {
        this.isActive = true;
        this.updatedAt = LocalDateTime.now();
    }

    public boolean isEligibleForScholarship(double averageGrade) {
        if (!isActive) return false;
        if (!"Очная".equals(educationForm)) return false;
        if (averageGrade < 4.0) return false;
        return true;
    }

    @Override
    public String toString() {
        return getFullName();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return id == student.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}