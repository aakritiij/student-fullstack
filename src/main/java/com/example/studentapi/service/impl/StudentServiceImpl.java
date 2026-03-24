package com.example.studentapi.service.impl;

import com.example.studentapi.dto.StudentDTO;
import com.example.studentapi.entity.Student;
import com.example.studentapi.repository.StudentRepository;
import com.example.studentapi.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;

    @Override
    public StudentDTO createStudent(StudentDTO dto) {
        Student student = new Student(null, dto.getName(), dto.getEmail());
        Student saved = repository.save(student);
        return new StudentDTO(saved.getId(), saved.getName(), saved.getEmail());
    }

    @Override
    public List<StudentDTO> getAllStudents() {
        return repository.findAll()
                .stream()
                .map(s -> new StudentDTO(s.getId(), s.getName(), s.getEmail()))
                .collect(Collectors.toList());
    }

    @Override
    public StudentDTO getStudentById(Long id) {
        Student s = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        return new StudentDTO(s.getId(), s.getName(), s.getEmail());
    }
}