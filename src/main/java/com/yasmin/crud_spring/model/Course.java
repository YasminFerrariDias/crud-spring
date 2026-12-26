package com.yasmin.crud_spring.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import jakarta.validation.constraints.Pattern;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Data
@Entity
@SQLDelete(sql = "UPDATE course SET status = 'Inativo' WHERE id = ?")
@SQLRestriction("status = 'Ativo'")
@JsonIgnoreProperties(value = { "_id" }, allowGetters = true)
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Course identifier")
    @JsonProperty("_id")
    private Long id;

    @Column(nullable = false)
    @NotBlank
    @Size(min = 5, max = 100)
    @Schema(description = "Course name")
    private String name;

    @Column(nullable = false)
    @NotBlank
    @Size(max = 100)
    @Pattern(regexp = "(?i)^(back-end|front-end)$")
    @Schema(description = "Course category")
    private String category;

    @Column(nullable = false)
    @Pattern(regexp = "^(Ativo|Inativo)$")
    @Schema(description = "Course status")
    private String status = "Ativo";
}
