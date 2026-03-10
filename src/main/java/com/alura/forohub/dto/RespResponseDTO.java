package com.alura.forohub.dto;

import com.alura.forohub.model.Response;

import java.time.LocalDateTime;

public record RespResponseDTO(
        Long id,
        String message,
        LocalDateTime creationDate,
        String user
) {
    public RespResponseDTO(Response response){
        this(response.getId(), response.getMessage(), response.getCreationDate(), response.getUser().getName());
    }
}
