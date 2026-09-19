package com.example.demo.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class Productdto {
	
	private int id;
	@NotNull(message = "Name cannot be null")
	private String name;
	@Min(value = 1, message = "Price must be greater than or equal to 1")
	private double price;
	@Size(max = 200, message = "Description cannot exceed 200 characters")
	
	private String description;
	@NotBlank(message = "Category cannot be blank")
	private String category;

}
