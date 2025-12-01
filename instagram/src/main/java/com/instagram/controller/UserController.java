package com.instagram.controller;

import com.instagram.dto.UserResponseDto;
import com.instagram.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("ap/v1/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping("getList")
    public List<UserResponseDto> getAllUserList(@RequestParam("user") String surname){
        return userService.getUserList(surname);
    }
}
