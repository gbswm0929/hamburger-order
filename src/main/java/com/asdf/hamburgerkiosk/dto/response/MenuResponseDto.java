package com.asdf.hamburgerkiosk.dto.response;

import com.asdf.hamburgerkiosk.entity.Menus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NonNull;

@Getter
@Builder
@AllArgsConstructor
public class MenuResponseDto {
    @NonNull private String name;

    private int price;

    @NonNull private Menus menu;
}
