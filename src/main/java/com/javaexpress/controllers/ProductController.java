package com.javaexpress.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.javaexpress.dto.ProductRequestDto;
import com.javaexpress.dto.ProductResponseDto;
import com.javaexpress.service.IProductService;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/products")
@Slf4j
public class ProductController {
	
	@Autowired
	private IProductService productService;
	
	@PostMapping
	//@ResponseBody
	@ResponseStatus(code = HttpStatus.CREATED)
	public ProductResponseDto getProduct(@Valid @RequestBody ProductRequestDto inputProductDto) {
		log.info("ProductController :: createProduct started for {}", inputProductDto.getName());
		return productService.addProduct(inputProductDto);
	}
	
	@GetMapping("/{productId}")
	public ProductResponseDto getProduct(@PathVariable Long productId) {
		log.info("ProductController :: fetchProduct started for {}", productId);
		return productService.getProductById(productId);
	}
	
	@PutMapping("/{productId}")
	@ResponseStatus(code = HttpStatus.CREATED)
	public ProductResponseDto updateProduct(@PathVariable Long productId, @Valid @RequestBody ProductRequestDto inputProductDto){
		log.info("ProductController :: updateProduct started for {} {}", productId, inputProductDto.getName());
		return productService.update(productId, inputProductDto);
	}
	
	@DeleteMapping("/{productId}")
	@ResponseStatus(code = HttpStatus.NO_CONTENT)
	public void deleteProduct(@PathVariable Long productId) {
		log.info("ProductController :: deleteProduct started for {}", productId);
		productService.deletedById(productId);
	}
	
	@GetMapping("/exists/{productId}")
	public boolean isProductExits(@PathVariable Long productId) {
		log.info("ProductController isProductExits {}",productId);
		return productService.isProductExits(productId);
	}
	
	@PutMapping("validateStock/{productId}")
	//@ResponseStatus(code = HttpStatus.OK)
	public boolean checkProductStock(@PathVariable Long productId, @RequestParam("q") Integer q) {
		log.info("ProductController checkProductStock for {} {}",productId, q);
		return productService.checkProductQuantityAvailable(productId, q);
	}
	
	
	
}
