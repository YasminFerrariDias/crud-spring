package com.yasmin.crud_spring.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.yasmin.crud_spring.dto.CourseDTO;
import com.yasmin.crud_spring.dto.mapper.CourseMapper;
import com.yasmin.crud_spring.exception.RecordNotFoundException;
import com.yasmin.crud_spring.model.Course;
import com.yasmin.crud_spring.repository.CourseRepository;

@Service
public class CourseService {
    
    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;

    public CourseService(CourseRepository courseRepository, CourseMapper courseMapper) {
        this.courseRepository = courseRepository;
        this.courseMapper = courseMapper;
    }

    public List<CourseDTO> list() {
        return courseRepository.findAll()
            .stream()
            .map(courseMapper::toDTO)
            .toList();
    }

    public CourseDTO findById(Long id) {
        return courseMapper.toDTO(findCourseById(id));
    }

    public CourseDTO create(CourseDTO courseDTO) {
        Course course = courseMapper.toEntity(courseDTO);
        return courseMapper.toDTO(courseRepository.save(course));
    }

    public CourseDTO update(Long id, CourseDTO courseDTO) {
        Course course = findCourseById(id);
        courseMapper.updateEntity(courseDTO, course);
        return courseMapper.toDTO(courseRepository.save(course));
    }

    public void delete(Long id) {
        courseRepository.delete(findCourseById(id));
    }

    private Course findCourseById(Long id) {
        return courseRepository.findById(id)
            .orElseThrow(() -> new RecordNotFoundException(id));
    }
}
