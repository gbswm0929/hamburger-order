package com.asdf.hamburgerkiosk.dto.request;

import com.asdf.hamburgerkiosk.entity.Menus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class MenuCreateRequestDto {
    @NotBlank
    private String name;

    @NotNull
    private int price;

    @NotNull
    private Menus menu;
}
