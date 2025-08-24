package com.klef.dev.service;

import java.util.List;
import com.klef.dev.entity.Student;

public interface StudentService {
    // Add student - no id param, Student entity only
    Student addStudent(Student student);

    // Get all students
    List<Student> getAllStudents();

    // Get student by id - id param needed
    Student getStudentById(int id);

    // Update student - student with id inside entity
    Student updateStudent(Student student);

    // Delete student by id - id param needed
    void deleteStudentById(int id);
}
