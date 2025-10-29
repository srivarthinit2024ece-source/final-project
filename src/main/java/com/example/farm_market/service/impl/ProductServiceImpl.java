package com.example.farm_market.service.impl;

import com.example.farm_market.model.dto.ProductDto;
import com.example.farm_market.model.entity.ProductEntity;
import com.example.farm_market.repository.ProductRepository;
import com.example.farm_market.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    private ProductRepository productRepository;

    @Override
    public List<ProductDto> getProducts() {
        List<ProductDto> productDtos = new ArrayList<>();
        List<ProductEntity> productEntities = productRepository.findAll();
        for (ProductEntity productEntity : productEntities) {
            ProductDto productDto = new ProductDto();
            productDto.setName(productEntity.getName());
            productDto.setCategory(productEntity.getCategory());
            productDto.setQuantity(productEntity.getQuantity());
            productDto.setPrice(productEntity.getPrice());
            productDtos.add(productDto);
        }
        return productDtos;
    }

    @Override
    public void createProduct(ProductDto productDto) {
        ProductEntity productEntity = new ProductEntity();
        productEntity.setName(productDto.getName());
        productEntity.setPrice(productDto.getPrice());
        productEntity.setCategory(productDto.getCategory());
        productEntity.setQuantity(productDto.getQuantity());
        productRepository.save(productEntity);
    }

    @Override
    public void updateProduct(Integer id, String name) {
        ProductEntity productEntity = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with ID: " + id));
        productEntity.setName(name);
        productEntity.setPrice(productEntity.getPrice());
        productEntity.setCategory(productEntity.getCategory());
        productEntity.setQuantity(productEntity.getQuantity());
        productRepository.save(productEntity);
    }


    @Override
    public void deleteProduct(Integer id) {
        if (productRepository.existsById(id)) {
            productRepository.deleteById(id);
        } else {
            throw new RuntimeException("Product not found with ID: " + id);
        }
    }
}
