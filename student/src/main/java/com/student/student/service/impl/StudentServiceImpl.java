package com.student.student.service.impl;

import com.student.student.dao.entity.StudentEntity;
import com.student.student.dao.repository.StudentRepository;
import com.student.student.dto.StudentRequestDto;
import com.student.student.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    private final StudentRepository repository;
    @Override
    public String addStudent(StudentRequestDto dto) {
        if(dto.getAge()<18){
            throw new RuntimeException("Yasiniz azdir deye qeydiyyat muumkun deyil");
        }
        StudentEntity student = new StudentEntity(dto.getName(),dto.getSurname(),dto.getAge(),dto.getLanguage());
        repository.save(student);
        return "Qeydiyyat ugurla basa catdi";
    }
}
