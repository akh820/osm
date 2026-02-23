package com.agh.osmbe.controller;

import com.agh.osmbe.RequestUserDto;
import com.agh.osmbe.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @Operation(summary = "로그인")
    @PostMapping("/login")
    public void login() {
    }

    @Operation(summary = "회원가입")
    @PostMapping("/signup")
    public void signup(@RequestBody RequestUserDto requestUserDto) {

    }

}
