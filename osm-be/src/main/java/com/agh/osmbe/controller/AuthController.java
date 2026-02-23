package com.agh.osmbe.controller;

import com.agh.osmbe.dto.RequestUserDto;
import com.agh.osmbe.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @Operation(summary = "로그인")
    @PostMapping("/login")
    public void login() {
    }

    //TODO : 동적 상태 코드가 필요한 곳에서는 ResponseEntity 사용해보기
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "회원가입")
    @PostMapping("/signup")
    public void signup(@RequestBody RequestUserDto requestUserDto) {
        authService.signup(requestUserDto);
    }

}
