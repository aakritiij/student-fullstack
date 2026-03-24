package com.example.studentapi.service;

import com.example.studentapi.dto.StudentDTO;
import java.util.List;

public interface StudentService {

    StudentDTO createStudent(StudentDTO dto);

    List<StudentDTO> getAllStudents();

    StudentDTO getStudentById(Long id);
}