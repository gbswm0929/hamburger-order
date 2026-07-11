package com.asdf.hamburgerkiosk.util;

import com.asdf.hamburgerkiosk.dto.request.MemberCreateRequestDto;
import com.asdf.hamburgerkiosk.dto.request.MenuCreateRequestDto;
import com.asdf.hamburgerkiosk.entity.*;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class DtoEntityMapper {
    public static Member toEntity(MemberCreateRequestDto dto) {
        return Member.builder()
                .phone(dto.getPhone())
                .role(Role.ADMIN)
                .build();
    }
    public static Menu toEntity(MenuCreateRequestDto dto) {
        return Menu.builder()
                .name(dto.getName())
                .price(dto.getPrice())
                .menu(dto.getMenu())
                .build();
    }
    public static Order toEntity() {
        return Order.builder().build();
    }

    public static OrderItem toEntity(Order order, Menu menu, int quantity) {
        return OrderItem.builder()
                .order(order)
                .menu(menu)
                .name(menu.getName())
                .price(menu.getPrice())
                .menus(menu.getMenu())
                .quantity(quantity)
                .build();
    }
}
