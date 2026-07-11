package com.asdf.hamburgerkiosk.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class MemberCreateRequestDto {
    @NotBlank
    private String name;

    @NotBlank
    @Pattern(regexp = "^(010-)[0-9]{4}-[0-9]{4}$")
    private String phone;
}
