package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.entity.ProductDetail;
import com.example.demo.repository.ProductDetailRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductDetailService {

	@Autowired
	private final ProductDetailRepository productDetailRepository;
	
	public ProductDetail findByName(String name) {
        return productDetailRepository.findByName(name)
                .orElseThrow(() -> new RuntimeException("ProductDetail not found with email: " + name));
    }
	
}
