package com.codeathon.hcl.service;

import com.codeathon.hcl.dto.StudentDTO;
import com.codeathon.hcl.entity.Student;
import com.codeathon.hcl.exception.ResourceNotFoundException;
import com.codeathon.hcl.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;

    public StudentServiceImpl(StudentRepository repository) {
        this.repository = repository;
    }

    @Override
    public Student create(StudentDTO dto) {
        Student s = new Student();
        s.setName(dto.getName());
        s.setEmail(dto.getEmail());
        s.setDepartment(dto.getDepartment());
        return repository.save(s);
    }

    @Override
    public List<Student> getAll() {
        return repository.findAll();
    }

    @Override
    public Student getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
    }

    @Override
    public Student update(Long id, StudentDTO dto) {
        Student existing = getById(id);
        existing.setName(dto.getName());
        existing.setEmail(dto.getEmail());
        existing.setDepartment(dto.getDepartment());
        return repository.save(existing);
    }

    @Override
    public void delete(Long id) {
        Student existing = getById(id);
        repository.delete(existing);
    }
}