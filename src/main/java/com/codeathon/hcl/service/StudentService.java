package com.codeathon.hcl.service;

import com.codeathon.hcl.dto.StudentDTO;
import com.codeathon.hcl.entity.Student;

import java.util.List;

public interface StudentService {
    Student create(StudentDTO dto);
    List<Student> getAll();
    Student getById(Long id);
    Student update(Long id, StudentDTO dto);
    void delete(Long id);
}