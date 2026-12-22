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
import jakarta.validation.constraints.Pattern;

@Entity
@JsonIgnoreProperties(value = { "_id" }, allowGetters = true)
public class Course {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Schema(readOnly = true)
	@JsonProperty("_id")
	private Long id;

	@NotBlank
	@Size(min = 5, max = 100)
	@Column(length = 100, nullable = false)
	private String name;

	@NotBlank
	@Size(max = 100)
	@Pattern(regexp = "Back-end|Front-end")
	@Column(length = 100, nullable = false)
	private String category;

	public Long getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}
}
