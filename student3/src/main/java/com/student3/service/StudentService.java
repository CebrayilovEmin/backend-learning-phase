package com.student3.service;

import com.student3.dto.StudentRequestDto;
import com.student3.dto.StudentResponseDto;

import java.util.List;

public interface StudentService {
//    void addUser(StudentRequestDto dto);
    void deleteUser(Long id);
//    StudentResponseDto updateUser(Long id,StudentRequestDto dto);
    List<StudentResponseDto> getUserList();
    StudentResponseDto getUser(Long id);
}
