package com.example.Security.controller;

import com.example.Security.config.AuthUtil;
import com.example.Security.dto.LoginRequestDto;
import com.example.Security.dto.LoginResponseDto;
import com.example.Security.dto.SignupResponseDto;
import com.example.Security.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto loginRequestDto) {
        LoginResponseDto login = authService.login(loginRequestDto);

        return ResponseEntity.ok(login);

    }

    @PostMapping("/signup")
    public ResponseEntity<SignupResponseDto> signup(@RequestBody LoginRequestDto signupRequestDto) {
        SignupResponseDto signup = authService.signup(signupRequestDto);

        return ResponseEntity.ok(signup);
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello";
    }

}
