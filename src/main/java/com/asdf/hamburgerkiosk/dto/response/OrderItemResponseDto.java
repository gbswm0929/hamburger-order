package com.asdf.hamburgerkiosk.dto.response;

import com.asdf.hamburgerkiosk.entity.Menus;
import lombok.Builder;
import lombok.Getter;
import lombok.NonNull;

@Getter
@Builder
public class OrderItemResponseDto {
    @NonNull private Long id;
    @NonNull private Long orderId;
    @NonNull private String name;
    @NonNull private int price;
    @NonNull private Menus menus;
    @NonNull private int quantity;
    @NonNull private int total;
}
