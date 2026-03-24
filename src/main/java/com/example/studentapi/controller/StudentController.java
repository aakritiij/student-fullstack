package com.example.studentapi.controller;

import com.example.studentapi.dto.StudentDTO;
import com.example.studentapi.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/students")   // API VERSIONING
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000") // for React later
public class StudentController {

    private final StudentService service;

    @PostMapping
    public StudentDTO create(@Valid @RequestBody StudentDTO dto) {
        return service.createStudent(dto);
    }

    @GetMapping
    public List<StudentDTO> getAll() {
        return service.getAllStudents();
    }

    @GetMapping("/{id}")
    public StudentDTO getById(@PathVariable Long id) {
        return service.getStudentById(id);
    }
}