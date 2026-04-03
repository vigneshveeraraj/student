package com.codeathon.hcl.mapper;

import com.codeathon.hcl.dto.StudentDTO;
import com.codeathon.hcl.entity.Student;

public class StudentMapper {

	private StudentMapper() {
		
	}
    public static Student toEntity(StudentDTO dto) {
        Student s = new Student();
        s.setName(dto.getName());
        s.setEmail(dto.getEmail());
        s.setDepartment(dto.getDepartment());
        return s;
    }
}