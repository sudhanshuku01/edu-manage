package com.sudhanshu.edumanage.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import jakarta.validation.Valid;
import com.sudhanshu.edumanage.dto.*;
import com.sudhanshu.edumanage.service.StudentService;
import com.sudhanshu.edumanage.model.Student;
import org.springframework.data.domain.Page;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentService service;

    @PostMapping
    public ApiResponse<Student> create(@Valid @RequestBody StudentDto dto) {
        Student s = toEntity(dto);
        Student saved = service.create(s);
        return new ApiResponse<>(true, "Student created", saved);
    }

    @PutMapping("/{id}")
    public ApiResponse<Student> update(@PathVariable Long id, @Valid @RequestBody StudentDto dto) {
        Student s = toEntity(dto);
        Student updated = service.update(id, s);
        return new ApiResponse<>(true, "Student updated", updated);
    }

    @DeleteMapping("/{id}")
    public ApiResponse<?> delete(@PathVariable Long id) {
        service.delete(id);
        return new ApiResponse<>(true, "Student deleted", null);
    }

    @GetMapping("/{id}")
    public ApiResponse<Student> get(@PathVariable Long id) {
        Student s = service.getById(id).orElseThrow(() -> new RuntimeException("Student not found"));
        return new ApiResponse<>(true, "Student fetched", s);
    }

    @GetMapping
    public ApiResponse<Page<Student>> list(
            @RequestParam(required = false) String search,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "ASC") String sortDir) {
        Page<Student> p = service.list(search, page, size, sortBy, sortDir);
        return new ApiResponse<>(true, "Students list", p);
    }

    // simple mapper
    private Student toEntity(StudentDto d) {
        Student s = new Student();
        s.setId(d.getId());
        s.setFirstName(d.getFirstName());
        s.setLastName(d.getLastName());
        s.setEmail(d.getEmail());
        s.setCourse(d.getCourse());
        s.setYear(d.getYear());
        return s;
    }
}
