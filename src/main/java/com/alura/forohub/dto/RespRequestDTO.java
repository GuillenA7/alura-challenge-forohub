package com.alura.forohub.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RespRequestDTO(
        @NotBlank(message = "El mensaje no debe estar vacio") String message,
        @NotNull Long topicId,
        @NotNull Long userId
) {
}
