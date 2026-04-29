package com.student.bll.interfaces;

import com.student.dal.models.AttendanceRecord;
import com.student.dal.models.Student;
import java.util.List;
import java.util.Optional;

public interface IStudentRepository {
    Optional<Student> getById(int id);
    List<Student> getAll();
    List<Student> getByGroupId(int groupId);
    List<Integer> getGradesByStudentId(int studentId);
    List<AttendanceRecord> getAttendanceByStudentId(int studentId);
    void save(Student student);
    void delete(int id);
    boolean exists(int id);
}