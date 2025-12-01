package com.student.student.controller;

import com.student.student.dto.StudentRequestDto;
import com.student.student.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService service;

    @PostMapping("add")
    public String addStudent(@RequestBody StudentRequestDto dto){
        return service.addStudent(dto);
    }
}
