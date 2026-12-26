package com.yasmin.crud_spring.dto.mapper;

import org.springframework.stereotype.Component;

import com.yasmin.crud_spring.dto.CourseDTO;
import com.yasmin.crud_spring.enums.Category;
import com.yasmin.crud_spring.model.Course;

@Component
public class CourseMapper {

    public CourseDTO toDTO(Course course) {
        return new CourseDTO(course.getId(), course.getName(), course.getCategory().getValue());
    }


    public Course toEntity(CourseDTO courseDTO) {
        return updateEntity(courseDTO, new Course());
    }

    public Course updateEntity(CourseDTO courseDTO, Course course) {
        course.setName(courseDTO.name());
        course.setCategory(Category.fromValue(courseDTO.category()));
        return course;
    }
}