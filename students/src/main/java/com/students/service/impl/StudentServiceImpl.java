package com.students.service.impl;

import com.students.dao.entity.StudentEntity;
import com.students.dao.repository.StudentRepository;
import com.students.dto.StudentRequestDto;
import com.students.exception.AgeNotSuitableException;
import com.students.mapper.StudentMapper;
import com.students.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;
    @Override
    public void addUser(StudentRequestDto dto) {
        if(dto.getAge()<18){
            throw new AgeNotSuitableException("yasiniz uygun deyil");
        }
        studentRepository.save(studentMapper.dtoToEntity(dto));

    }

    @Override
    public List<StudentRequestDto> getAllStudent(String surname) {
        return studentMapper.entityToDtoList(studentRepository.getAllStudent(surname));
    }
}
