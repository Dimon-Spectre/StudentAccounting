package com.student.tests.models;

import com.student.dal.models.Student;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest {

    private Student student;

    @BeforeEach
    void setUp() {
        student = new Student(1, "Иван", "Петров", "Иванович",
                "СБ-2024-001", LocalDate.of(2024, 9, 1), "Очная", 101);
    }

    @Test
    @DisplayName("Конструктор с валидными параметрами создаёт студента")
    void constructor_ValidParameters_CreatesStudent() {
        assertEquals(1, student.getId());
        assertEquals("Иван", student.getFirstName());
        assertEquals("Петров", student.getLastName());
        assertEquals("Иванович", student.getPatronymic());
        assertEquals("СБ-2024-001", student.getStudentCardNumber());
        assertEquals("Очная", student.getEducationForm());
        assertEquals(101, student.getGroupId());
        assertTrue(student.isActive());
    }

    @Test
    @DisplayName("Null patronymic устанавливается как пустая строка")
    void constructor_NullPatronymic_SetsEmptyString() {
        Student s = new Student(1, "Иван", "Петров", null,
                "СБ-001", LocalDate.of(2024, 9, 1), "Очная", 101);
        assertEquals("", s.getPatronymic());
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1, -100})
    @DisplayName("Невалидный id выбрасывает исключение")
    void constructor_InvalidId_ThrowsException(int invalidId) {
        assertThrows(IllegalArgumentException.class, () ->
                new Student(invalidId, "Иван", "Петров", "Иванович",
                        "СБ-001", LocalDate.of(2024, 9, 1), "Очная", 101));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @DisplayName("Невалидное имя выбрасывает исключение")
    void constructor_InvalidFirstName_ThrowsException(String invalidName) {
        assertThrows(IllegalArgumentException.class, () ->
                new Student(1, invalidName, "Петров", "Иванович",
                        "СБ-001", LocalDate.of(2024, 9, 1), "Очная", 101));
    }

    @Test
    @DisplayName("Дата зачисления в будущем выбрасывает исключение")
    void constructor_FutureEnrollmentDate_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () ->
                new Student(1, "Иван", "Петров", "Иванович",
                        "СБ-001", LocalDate.now().plusDays(1), "Очная", 101));
    }

    @Test
    @DisplayName("GetFullName с отчеством возвращает ФИО полностью")
    void getFullName_WithPatronymic_ReturnsFullName() {
        assertEquals("Петров Иван Иванович", student.getFullName());
    }

    @Test
    @DisplayName("GetFullName без отчества возвращает Фамилию и Имя")
    void getFullName_WithoutPatronymic_ReturnsNameAndSurname() {
        Student s = new Student(1, "Иван", "Петров", "",
                "СБ-001", LocalDate.of(2024, 9, 1), "Очная", 101);
        assertEquals("Петров Иван", s.getFullName());
    }

    @Test
    @DisplayName("Deactivate деактивирует студента")
    void deactivate_SetsActiveToFalse() {
        student.deactivate();
        assertFalse(student.isActive());
    }

    @Test
    @DisplayName("Reactivate активирует студента")
    void reactivate_SetsActiveToTrue() {
        student.deactivate();
        student.reactivate();
        assertTrue(student.isActive());
    }

    @Test
    @DisplayName("Студент очной формы с хорошими оценками получает стипендию")
    void isEligibleForScholarship_Eligible_ReturnsTrue() {
        assertTrue(student.isEligibleForScholarship(4.2));
    }

    @Test
    @DisplayName("Неактивный студент не получает стипендию")
    void isEligibleForScholarship_NotActive_ReturnsFalse() {
        student.deactivate();
        assertFalse(student.isEligibleForScholarship(4.2));
    }

    @Test
    @DisplayName("Студент заочной формы не получает стипендию")
    void isEligibleForScholarship_PartTime_ReturnsFalse() {
        Student partTime = new Student(1, "Иван", "Петров", "Иванович",
                "СБ-001", LocalDate.of(2024, 9, 1), "Заочная", 101);
        assertFalse(partTime.isEligibleForScholarship(4.2));
    }

    @Test
    @DisplayName("Студент с низким средним баллом не получает стипендию")
    void isEligibleForScholarship_LowAverage_ReturnsFalse() {
        assertFalse(student.isEligibleForScholarship(3.5));
    }

    @Test
    @DisplayName("toString возвращает полное имя")
    void toString_ReturnsFullName() {
        assertEquals(student.getFullName(), student.toString());
    }

    @Test
    @DisplayName("equals сравнивает по id")
    void equals_ComparesById() {
        Student sameId = new Student(1, "Другой", "Другой", null,
                "СБ-999", LocalDate.of(2024, 9, 1), "Очная", 101);


        assertEquals(student, sameId);

        assertNotEquals(student.toString(), sameId.toString());
        assertEquals("Петров Иван Иванович", student.toString());
        assertEquals("Другой Другой", sameId.toString());
    }
}