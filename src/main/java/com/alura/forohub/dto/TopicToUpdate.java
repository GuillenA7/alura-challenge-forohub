package com.alura.forohub.dto;

public record TopicToUpdate(
        String title,
        String message,
        Boolean status
) {
}
