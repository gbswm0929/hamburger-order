package com.asdf.hamburgerkiosk.controller;

import com.asdf.hamburgerkiosk.dto.request.OrderCreateRequestDto;
import com.asdf.hamburgerkiosk.dto.response.ApiResponse;
import com.asdf.hamburgerkiosk.dto.response.OrderResponseDto;
import com.asdf.hamburgerkiosk.dto.response.PageResponse;
import com.asdf.hamburgerkiosk.dto.response.SaleResponseDto;
import com.asdf.hamburgerkiosk.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/order")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<ApiResponse<OrderResponseDto>> c(@Valid @RequestBody OrderCreateRequestDto dto) {
        return ResponseEntity.status(201).body(ApiResponse.created(orderService.c(dto)));
    }

    @GetMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<ApiResponse<PageResponse<OrderResponseDto>>> r(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortField,
            @RequestParam(defaultValue = "desc") String sortDir
    ) {
        return ResponseEntity.ok(ApiResponse.success(orderService.r(page, size, sortField, sortDir)));
    }

    @GetMapping("/{orderId}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<ApiResponse<OrderResponseDto>> r2(@PathVariable(name = "orderId") Long id) {
        return ResponseEntity.ok(ApiResponse.success(orderService.r2(id)));
    }

    @GetMapping("/sale")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<ApiResponse<SaleResponseDto>> sale(
            @RequestParam(defaultValue = "day") String unit
    ) {
        return ResponseEntity.ok(ApiResponse.success(orderService.sale(unit)));
    }
}
