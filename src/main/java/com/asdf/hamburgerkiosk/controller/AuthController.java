package com.asdf.hamburgerkiosk.controller;

import com.asdf.hamburgerkiosk.dto.request.AuthenticationRequestDto;
import com.asdf.hamburgerkiosk.dto.request.MemberCreateRequestDto;
import com.asdf.hamburgerkiosk.dto.response.ApiResponse;
import com.asdf.hamburgerkiosk.dto.response.AuthenticationResponseDto;
import com.asdf.hamburgerkiosk.dto.response.MemberResponseDto;
import com.asdf.hamburgerkiosk.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<ApiResponse<MemberResponseDto>> c(@Valid @RequestBody MemberCreateRequestDto dto) {
        return ResponseEntity.ok(ApiResponse.success(authService.signup(dto)));
    }

    @PostMapping("/signin")
    public ResponseEntity<ApiResponse<AuthenticationResponseDto>> r(@Valid @RequestBody AuthenticationRequestDto dto) {
        return ResponseEntity.ok(ApiResponse.success("로그인 성공", authService.singin(dto)));
    }
}
