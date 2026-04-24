package com.example.Security.service;

import com.example.Security.UsersRepository;
import com.example.Security.config.AuthUtil;
import com.example.Security.dto.LoginRequestDto;
import com.example.Security.dto.LoginResponseDto;
import com.example.Security.dto.SignupResponseDto;
import com.example.Security.entity.Users;
import org.apache.catalina.User;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class AuthService {

    private AuthenticationManager authenticationManager;
    private UsersRepository usersRepository;
    private AuthUtil authUtil;

    public LoginResponseDto login(@RequestBody LoginRequestDto loginRequestDto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(), loginRequestDto.getPassword())
        );

        Users users = (Users) authentication.getPrincipal();

        String token = authUtil.generateAccessToken(users);

        return new LoginResponseDto(token, users.getId());
    }

    public SignupResponseDto signup(@RequestBody LoginRequestDto signupRequestDto) {
        Users users = usersRepository.findByUsername(signupRequestDto.getUsername());
        if (users != null) throw new IllegalArgumentException("User already exists");

        users = usersRepository.save(Users.builder()
                .username(signupRequestDto.getUsername())
                .password(signupRequestDto.getPassword())
                .build()
        );

        return new SignupResponseDto(users.getId(), users.getUsername());
    }

}
