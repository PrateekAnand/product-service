package com.javaexpress.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.javaexpress.dto.ProductResponseDto;
import com.javaexpress.models.Product;
@Mapper(componentModel = "spring")
public interface IProductMapper {

	
	Product toEntity(ProductResponseDto productResponseDto);
	
	
}
