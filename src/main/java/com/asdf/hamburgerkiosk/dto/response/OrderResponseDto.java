package com.asdf.hamburgerkiosk.dto.response;

import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Builder
@AllArgsConstructor
public class OrderResponseDto {
    @NonNull private Long id;
    @NonNull private LocalDateTime createdAt;
    @NonNull private List<OrderItemResponseDto> orderItem;
    @NonNull private int total;
}
