package com.yasmin.crud_spring.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CourseDTO(
    Long id,
    @NotBlank @Size(min = 5, max = 100) String name,
    @NotBlank @Size(max = 100) @Pattern(regexp = "(?i)Back-end|Front-end") String category
) {

}