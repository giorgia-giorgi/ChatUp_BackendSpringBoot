package com.giorgi.chat.controller;


import com.giorgi.chat.dto.LoginResponseDto;
import com.giorgi.chat.dto.UserRequestDto;
import com.giorgi.chat.dto.UserResponseDto;
import com.giorgi.chat.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {
    @Autowired
    private UserService userService;

    // GET di test
    @GetMapping("/ping")
    public String ping() {
        return "pong";
    }

    // GET con parametro
    @GetMapping("/hello")
    public String hello(@RequestParam(defaultValue = "mondo") String nome) {
        return "Ciao " + nome + "!";
    }

    @PostMapping("/session")
    public LoginResponseDto doLogin(@RequestBody UserRequestDto userRequestDto) {
        Long id = userService.save(userRequestDto);
        return new LoginResponseDto(id);
    }

    @GetMapping("/users")
    public List<UserResponseDto> users() {
        return userService.getAll();
    }
}
