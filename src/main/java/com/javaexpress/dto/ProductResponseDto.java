package com.javaexpress.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class ProductResponseDto {
	
	private Long id;
	private String name;
	private String description;
	private BigDecimal price;
	private Integer stock;
	
	/*
	@JsonIgnore
	private LocalDateTime pcreateDateTime= LocalDateTime.now();
	*/
}
