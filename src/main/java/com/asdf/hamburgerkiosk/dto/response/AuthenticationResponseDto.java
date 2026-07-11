package com.asdf.hamburgerkiosk.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NonNull;

@Getter
@Builder
@AllArgsConstructor
public class AuthenticationResponseDto {
    @NonNull private String accessToken;
    @NonNull private String refreshToken;
    @NonNull private String tokenType;
    @NonNull private long expiresIn;
    @NonNull private String name;
    @NonNull private String role;
}
