package com.javaexpress.service;

import java.util.Optional;

import org.mapstruct.ap.shaded.freemarker.core.ReturnInstruction.Return;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.javaexpress.models.Product;
import com.javaexpress.dto.ProductRequestDto;
import com.javaexpress.dto.ProductResponseDto;
import com.javaexpress.exception.ProductNotFoundException;
import com.javaexpress.mappers.IProductMapper;
//import com.javaexpress.mapper.IProductMapper;
import com.javaexpress.repository.IProductRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class ProductServiceImpl implements IProductService {
	
	@Autowired
	private IProductRepository productRepository;
	
	@Autowired
	private IProductMapper productMapper;
	
	@Override
	public ProductResponseDto addProduct(ProductRequestDto productRequestDto) {
		log.info("ProductServiceImpl :: save started for {}", productRequestDto.getName());
		/*
		Product product=productMapper.toEntity(productDto);
		Product dbProduct= productRepository.save(product);
		
		ProductResponseDto result=productMapper.toDto(dbProduct);
		*/
		Product product=new Product();
		BeanUtils.copyProperties(productRequestDto, product);
		Product dbProduct= productRepository.save(product);
		
		return mapToDto(dbProduct);
	}

	@Override
	public ProductResponseDto getProductById(Long productId) {
		log.info("ProductServiceImpl :: findById started for {}", productId);
		/*
		Optional<Product> optional=productRepository.findById(productId);
		if(optional.isPresent()) {
			Product dbProduct=optional.get();
			
			ProductResponseDto result=productMapper.toDto(dbProduct);
			return result;
			//return mapToDto(dbProduct);
		}else {
			throw new ProductNotFoundException("Product Not Found in DB");
		}
		*/
		return productRepository.findById(productId)
								.map(p-> mapToDto(p))
								.orElseThrow(()->new ProductNotFoundException("Product Not Found in DB"));
	}

	@Override
	public ProductResponseDto update(Long productId, ProductRequestDto productRequestDto) {
		log.info("ProductServiceImpl :: update started for {} {}", productId, productRequestDto.getName());
		getProductById(productId);
		
		//Product product=productMapper.toEntity(productRequestDto);
		Product product=new Product();
		BeanUtils.copyProperties(productRequestDto, product);
		product.setId(productId);
		
		Product dbProduct=productRepository.save(product); // updating the record in db
		/*
		ProductResponseDto result = productMapper.toDto(dbProduct);
		return result;
		*/
		return mapToDto(dbProduct);
	}

	@Override
	public void deletedById(Long productId) {
		log.info("ProductServiceImpl :: deleteById started for {}", productId);
		getProductById(productId);
		
		productRepository.deleteById(productId);
		
	}
	

	public ProductResponseDto mapToDto(Product product) {
		log.info("ProductResponseDto returning API Response");
		ProductResponseDto response = new ProductResponseDto();
		BeanUtils.copyProperties(product, response);
		return response;
	}

	@Override
	public boolean isProductExits(Long productId) {
		log.info("ProductServiceImpl :: isProductExits started for {} ", productId);
		return productRepository.existsById(productId);
	}

	@Override
	public boolean checkProductQuantityAvailable(Long productId, Integer quantity) {
		log.info("ProductServiceImpl :: checkProductQuantityAvailable started for {} {}", productId, quantity);
		Product product=productRepository.findById(productId).orElseThrow(()->new ProductNotFoundException("Product Not Found in DB"));
		Integer stock=product.getStock();
		if (quantity<stock) {
			product.setStock(stock-quantity);
			productRepository.save(product);
			log.info("Product Stock updated fpr productId {}", productId);
			return true;
		}
		else {
			return false;
		}
	}

}
