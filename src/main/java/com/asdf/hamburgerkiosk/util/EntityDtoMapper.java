package com.asdf.hamburgerkiosk.util;

import com.asdf.hamburgerkiosk.dto.response.*;
import com.asdf.hamburgerkiosk.entity.Member;
import com.asdf.hamburgerkiosk.entity.Menu;
import com.asdf.hamburgerkiosk.entity.Order;
import com.asdf.hamburgerkiosk.entity.OrderItem;

import java.util.stream.Collectors;

public class EntityDtoMapper {
    public static MemberResponseDto toDto(Member entity) {
        return MemberResponseDto.builder()
                .phone(entity.getPhone())
                .role(entity.getRole())
                .build();
    }
    public static MenuResponseDto toDto(Menu menu) {
        return MenuResponseDto.builder()
                .name(menu.getName())
                .price(menu.getPrice())
                .menu(menu.getMenu())
                .build();
    }
    public static AuthenticationResponseDto toDto(String accessToken, String refreshToken, long expiresIn, String name, String role) {
        return AuthenticationResponseDto.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .tokenType("Bearer")
                .expiresIn(expiresIn)
                .name(name)
                .role(role)
                .build();
    }
    public static OrderResponseDto toDto(Order order) {
        return OrderResponseDto.builder()
                .id(order.getId())
                .createdAt(order.getCreatedAt())
                .orderItem(order.getOrderItem().stream()
                        .map(EntityDtoMapper::toDto)
                        .collect(Collectors.toList()))
                .total(order.getTotal())
                .build();
    }

    private static OrderItemResponseDto toDto(OrderItem orderItem) {
        return OrderItemResponseDto.builder()
                .id(orderItem.getId())
                .orderId(orderItem.getOrder().getId())
                .name(orderItem.getName())
                .price(orderItem.getPrice())
                .menus(orderItem.getMenus())
                .quantity(orderItem.getQuantity())
                .total(orderItem.total())
                .build();
    }
}
