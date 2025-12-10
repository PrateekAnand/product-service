package com.javaexpress.service;

import com.javaexpress.dto.ProductRequestDto;
import com.javaexpress.dto.ProductResponseDto;

public interface IProductService {
	
	ProductResponseDto addProduct(ProductRequestDto product);
	ProductResponseDto getProductById(Long productId);
	ProductResponseDto update(Long productId,ProductRequestDto product);
	void deletedById(Long productId);
	boolean isProductExits(Long productId);
	
	boolean checkProductQuantityAvailable(Long productId, Integer quantity);
}
