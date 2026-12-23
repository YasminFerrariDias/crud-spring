package com.yasmin.crud_spring.model;

import static org.junit.jupiter.api.Assertions.assertTrue;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.Test;

class CourseValidationTest {

    @Test
    void acceptsLowercaseCategoryValuesSentByAngular() {
        Course course = new Course();
        course.setName("Curso Angular");
        course.setCategory("front-end");

        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            Validator validator = factory.getValidator();
            assertTrue(validator.validate(course).isEmpty());
        }
    }

    @Test
    void rejectsUnsupportedCategoryValues() {
        Course course = new Course();
        course.setName("Curso Angular");
        course.setCategory("mobile");

        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            Validator validator = factory.getValidator();
            assertTrue(validator.validate(course).stream()
                .anyMatch(violation -> violation.getPropertyPath().toString().equals("category")));
        }
    }
}
