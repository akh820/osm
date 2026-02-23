package com.agh.osmbe.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;

@Getter
@Schema(description = "회원가입 요청")
public class RequestUserDto {

    @Schema(example = "hong@example.com", requiredMode = Schema.RequiredMode.REQUIRED)
    private String email;

    @Schema(example = "password123", requiredMode = Schema.RequiredMode.REQUIRED)
    private String password;

    @Schema(example = "홍길동", requiredMode = Schema.RequiredMode.REQUIRED)
    private String name;
}

