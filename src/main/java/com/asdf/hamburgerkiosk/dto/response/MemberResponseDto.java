package com.asdf.hamburgerkiosk.dto.response;

import com.asdf.hamburgerkiosk.entity.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NonNull;

@Getter
@Builder
@AllArgsConstructor
public class MemberResponseDto {
    @NonNull private String phone;

    @NonNull private Role role;
}
