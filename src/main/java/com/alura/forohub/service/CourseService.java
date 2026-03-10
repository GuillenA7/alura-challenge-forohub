package com.alura.forohub.service;

import com.alura.forohub.dto.CourseRequestDTO;
import com.alura.forohub.dto.CourseResponseDTO;
import com.alura.forohub.model.Course;
import com.alura.forohub.repository.CourseRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Transactional
    public CourseResponseDTO register(CourseRequestDTO data) {
        var course = new Course();
        course.setName(data.name());
        course.setCategory(data.category());
        courseRepository.save(course);
        return new CourseResponseDTO(course);
    }

    @Transactional(readOnly = true)
    public Page<CourseResponseDTO> getAll(Pageable pagination) {
        return courseRepository.findAll(pagination).map(CourseResponseDTO::new);
    }
}
