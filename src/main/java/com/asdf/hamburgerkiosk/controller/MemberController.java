package com.asdf.hamburgerkiosk.controller;

import com.asdf.hamburgerkiosk.dto.response.ApiResponse;
import com.asdf.hamburgerkiosk.dto.response.MemberResponseDto;
import com.asdf.hamburgerkiosk.dto.response.PageResponse;
import com.asdf.hamburgerkiosk.security.CustomUserDetails;
import com.asdf.hamburgerkiosk.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/member")
@RequiredArgsConstructor
public class MemberController {
    private final MemberService memberService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<MemberResponseDto>>> r() {
        return ResponseEntity.ok(ApiResponse.success(memberService.r()));
    }

    @GetMapping("/{phone}")
    public ResponseEntity<ApiResponse<MemberResponseDto>> r2(@PathVariable String phone) {
        return ResponseEntity.ok(ApiResponse.success(memberService.r2(phone)));
    }

    @DeleteMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<Void>> d(@AuthenticationPrincipal CustomUserDetails userDetails) {
        memberService.d(userDetails.getUsername());
        return ResponseEntity.ok(ApiResponse.noContent());
    }
}
