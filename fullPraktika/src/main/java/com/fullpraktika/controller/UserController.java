package com.fullpraktika.controller;

import com.fullpraktika.dto.UserRequestDto;
import com.fullpraktika.dto.UserResponseDto;
import com.fullpraktika.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("add")
    public void addUser(@RequestBody @Valid UserRequestDto dto){
        userService.addUser(dto);
    }

    @PostMapping("addList")
    public void addUserList(@RequestBody @Valid List<UserRequestDto> dtoList){
        userService.addUserList(dtoList);
    }

    @GetMapping("get/{id}")
    public UserResponseDto getUser(@PathVariable Long id){
        return userService.getUser(id);
    }

    @GetMapping("getList")
    public List<UserResponseDto> getUserList(){
        return userService.getUserList();
    }

    @GetMapping("getName/{name}")
    public UserResponseDto getUserName(@PathVariable @Valid String name){
        return userService.getUserName(name);
    }
}
