package com.students.controller;

import com.students.dao.entity.StudentEntity;
import com.students.dto.StudentRequestDto;
import com.students.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/v1/student")
@RequiredArgsConstructor
public class UserController {
    private final StudentService studentService;

    @GetMapping("/studentList")
    List<StudentRequestDto> getAllStudent(@RequestParam("surname") String surname){
        return studentService.getAllStudent(surname);
    }
}
