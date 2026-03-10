package com.alura.forohub.dto;

import com.alura.forohub.model.Course;

public record CourseResponseDTO(Long id, String name, String category) {
    public CourseResponseDTO(Course course){
        this(course.getId(), course.getName(),course.getCategory());
    }
}

