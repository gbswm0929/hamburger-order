package com.asdf.hamburgerkiosk.controller;

import com.asdf.hamburgerkiosk.dto.request.MenuCreateRequestDto;
import com.asdf.hamburgerkiosk.dto.request.MenuUpdateRequestDto;
import com.asdf.hamburgerkiosk.dto.response.ApiResponse;
import com.asdf.hamburgerkiosk.dto.response.MenuResponseDto;
import com.asdf.hamburgerkiosk.dto.response.PageResponse;
import com.asdf.hamburgerkiosk.service.MenuService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/menu")
@RequiredArgsConstructor
public class MenuController {
    private final MenuService menuService;

    @PostMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<ApiResponse<MenuResponseDto>> c(@Valid @RequestBody MenuCreateRequestDto dto) {
        return ResponseEntity.status(201).body(ApiResponse.created(menuService.c(dto)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<MenuResponseDto>>> r(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "name") String sortField,
            @RequestParam(defaultValue = "desc") String sortDir
    ) {
        return ResponseEntity.ok(ApiResponse.success(menuService.r(page, size, sortField, sortDir)));
    }

    @GetMapping("/{menu}")
    public ResponseEntity<ApiResponse<MenuResponseDto>> r2(@PathVariable(name = "menu") String name) {
        return ResponseEntity.ok(ApiResponse.success(menuService.r2(name)));
    }

    @PutMapping("/{menu}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<ApiResponse<MenuResponseDto>> u(@PathVariable(name = "menu") String name, @Valid @RequestBody MenuUpdateRequestDto dto) {
        return ResponseEntity.ok(ApiResponse.success("수정됨", menuService.u(name, dto)));
    }

    @DeleteMapping("/{menu}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> d(@PathVariable(name = "menu") String name) {
        menuService.d(name);
        return ResponseEntity.ok(ApiResponse.noContent());
    }
}
