package com.student3.service.impl;

import com.student3.dao.entity.StudentEntity;
import com.student3.dao.repository.StudentRepository;
import com.student3.dto.StudentRequestDto;
import com.student3.dto.StudentResponseDto;
import com.student3.mapper.StudentMapper;
import com.student3.service.StudentService;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;


//    @Override
//    public void addUser(StudentRequestDto dto) {
//        StudentEntity entity = StudentEntity.builder()
//                .name(dto.getName())
//                .surname(dto.getSurname())
//                .build();
//        studentRepository.save(entity);
//    }

    @Override
    public void deleteUser(Long id) {
        StudentEntity entity = studentRepository.findById(id).orElseThrow();
        studentRepository.delete(entity);

    }

//    @Override
//    public StudentResponseDto updateUser(Long id,StudentRequestDto dto) {
//       StudentEntity entity = studentRepository.findById(id).orElseThrow();
//
//        if(dto.getName()== null){
//            entity.setName(entity.getName());
//        }
//        if(dto.getSurname()==null){
//            entity.setSurname(entity.getSurname());
//        }
//        entity.setName(dto.getName());
//        entity.setSurname(dto.getSurname());
//
//        studentRepository.save(entity);
//        return studentMapper.entityToDto(entity);
//
//    }

    @Override
    public List<StudentResponseDto> getUserList() {
        return studentMapper.entityToDtoList(studentRepository.findAll());
    }

    @Override
    public StudentResponseDto getUser(Long id) {
        return studentMapper.entityToDto(studentRepository.findById(id).orElseThrow());
    }
}
