package com.student3.controller;

import com.student3.dto.StudentRequestDto;
import com.student3.dto.StudentResponseDto;
import com.student3.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/user")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;

//    @PostMapping("add")
//    public void addUser(@RequestBody StudentRequestDto dto){
//        studentService.addUser(dto);
//
//    }

    @DeleteMapping("delete/{id}")
    public void deleteUser(@PathVariable Long id){
        studentService.deleteUser(id);
    }

//    @PutMapping("update/{id}")
//    public StudentResponseDto updateUser(@PathVariable Long id,@RequestBody StudentRequestDto dto){
//        return studentService.updateUser(id,dto);
//
//    }
    @GetMapping("getList")
    public List<StudentResponseDto> getUserList(){
        return studentService.getUserList();
    }
    @GetMapping("get/{id}")
    public StudentResponseDto getUser(@PathVariable Long id){
        return studentService.getUser(id);
    }


}
