package com.example.Security.service;

import com.example.Security.Repository.UsersRepository;
import com.example.Security.config.AuthUtil;
import com.example.Security.dto.LoginRequestDto;
import com.example.Security.dto.LoginResponseDto;
import com.example.Security.dto.SignupResponseDto;
import com.example.Security.entity.Users;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UsersRepository usersRepository;
    private final AuthUtil authUtil;

    private final PasswordEncoder passwordEncoder;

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
                .password(passwordEncoder.encode(signupRequestDto.getPassword()))
                .build()
        );

        return new SignupResponseDto(users.getId(), users.getUsername());
    }

}
