package com.student.tests.services;

import com.student.bll.interfaces.IStudentRepository;
import com.student.bll.services.StudentService;
import com.student.dal.models.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private IStudentRepository repository;

    private StudentService service;
    private Student testStudent;

    @BeforeEach
    void setUp() {
        service = new StudentService(repository);
        testStudent = new Student(1, "Иван", "Петров", "Иванович",
                "СБ-001", LocalDate.of(2024, 9, 1), "Очная", 101);
    }

    @Test
    @DisplayName("Конструктор с null репозиторием выбрасывает исключение")
    void constructor_NullRepository_ThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> new StudentService(null));
    }

    @Test
    @DisplayName("GetStudentReport для валидного студента возвращает отчёт")
    void getStudentReport_ValidStudent_ReturnsCompleteReport() {
        when(repository.getById(1)).thenReturn(Optional.of(testStudent));
        when(repository.getGradesByStudentId(1)).thenReturn(List.of(5, 4, 5, 4));
        when(repository.getAttendanceByStudentId(1)).thenReturn(List.of());

        var report = service.getStudentReport(1);

        assertNotNull(report);
        assertEquals(1, report.getStudentId());
        assertEquals("Петров Иван Иванович", report.getFullName());
        assertEquals(4.5, report.getAverageGrade(), 0.1);
        assertEquals("A", report.getLetterGrade());
        assertTrue(report.isPassing());
        assertTrue(report.isEligibleForScholarship());
    }

    @Test
    @DisplayName("GetStudentReport для несуществующего студента выбрасывает исключение")
    void getStudentReport_StudentNotFound_ThrowsException() {
        when(repository.getById(999)).thenReturn(Optional.empty());

        assertThrows(NoSuchElementException.class,
                () -> service.getStudentReport(999));
    }

    @Test
    @DisplayName("GetStudentReport для неактивного студента выбрасывает исключение")
    void getStudentReport_StudentNotActive_ThrowsException() {
        testStudent.deactivate();
        when(repository.getById(1)).thenReturn(Optional.of(testStudent));

        assertThrows(IllegalStateException.class,
                () -> service.getStudentReport(1));
    }

    @Test
    @DisplayName("GetStudentReport для студента без оценок корректно обрабатывается")
    void getStudentReport_NoGrades_HandlesGracefully() {
        when(repository.getById(1)).thenReturn(Optional.of(testStudent));
        when(repository.getGradesByStudentId(1)).thenReturn(List.of());
        when(repository.getAttendanceByStudentId(1)).thenReturn(List.of());

        var report = service.getStudentReport(1);

        assertEquals(0, report.getAverageGrade());
        assertEquals("No grades", report.getLetterGrade());
        assertFalse(report.isPassing());
        assertFalse(report.isEligibleForScholarship());
    }

    @Test
    @DisplayName("CheckScholarshipEligibility для подходящего студента возвращает true")
    void checkScholarshipEligibility_EligibleStudent_ReturnsTrue() {
        when(repository.getById(1)).thenReturn(Optional.of(testStudent));
        when(repository.getGradesByStudentId(1)).thenReturn(List.of(5, 5, 4, 5));

        boolean result = service.checkScholarshipEligibility(1);

        assertTrue(result);
    }

    @Test
    @DisplayName("CheckScholarshipEligibility для неподходящего студента возвращает false")
    void checkScholarshipEligibility_NotEligibleStudent_ReturnsFalse() {
        when(repository.getById(1)).thenReturn(Optional.of(testStudent));
        when(repository.getGradesByStudentId(1)).thenReturn(List.of(3, 3, 4, 3));

        boolean result = service.checkScholarshipEligibility(1);

        assertFalse(result);
    }

    @Test
    @DisplayName("CheckScholarshipEligibility для неактивного студента возвращает false")
    void checkScholarshipEligibility_NotActiveStudent_ReturnsFalse() {
        testStudent.deactivate();
        when(repository.getById(1)).thenReturn(Optional.of(testStudent));
        // Удалите строку: when(repository.getGradesByStudentId(1)).thenReturn(List.of(5, 5, 5));

        boolean result = service.checkScholarshipEligibility(1);

        assertFalse(result);
    }

    @Test
    @DisplayName("CheckScholarshipEligibility для студента без оценок возвращает false")
    void checkScholarshipEligibility_NoGrades_ReturnsFalse() {
        when(repository.getById(1)).thenReturn(Optional.of(testStudent));
        when(repository.getGradesByStudentId(1)).thenReturn(List.of());

        boolean result = service.checkScholarshipEligibility(1);

        assertFalse(result);
    }

    @Test
    @DisplayName("Проверка взаимодействия с репозиторием для getStudentReport")
    void getStudentReport_VerifiesRepositoryCalls() {
        when(repository.getById(1)).thenReturn(Optional.of(testStudent));
        when(repository.getGradesByStudentId(1)).thenReturn(List.of(5, 4));
        when(repository.getAttendanceByStudentId(1)).thenReturn(List.of());

        service.getStudentReport(1);

        verify(repository, times(1)).getById(1);
        verify(repository, times(1)).getGradesByStudentId(1);
        verify(repository, times(1)).getAttendanceByStudentId(1);
    }
}