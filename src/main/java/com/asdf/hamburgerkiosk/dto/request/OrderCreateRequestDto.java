package com.asdf.hamburgerkiosk.dto.request;

import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Getter
@NoArgsConstructor
public class OrderCreateRequestDto {
    private List<Map<String, Object>> orderItem;
}
