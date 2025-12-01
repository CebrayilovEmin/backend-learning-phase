package com.students.service;

import com.students.dao.entity.StudentEntity;
import com.students.dto.StudentRequestDto;

import java.util.List;

public interface StudentService {
    void addUser(StudentRequestDto dto);
    List<StudentRequestDto> getAllStudent(String surname);
}
