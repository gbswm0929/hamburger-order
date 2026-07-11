package com.asdf.hamburgerkiosk.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NonNull;

import java.time.LocalDateTime;

@Getter
@Builder
@AllArgsConstructor
public class SaleResponseDto {
    @NonNull private String unit;
    @NonNull private LocalDateTime from;
    @NonNull private LocalDateTime to;
    @NonNull private int totalSales;
    @NonNull private long orderCount;
}
