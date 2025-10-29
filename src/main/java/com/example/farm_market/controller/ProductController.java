package com.example.farm_market.controller;

import com.example.farm_market.model.dto.ProductDto;
import com.example.farm_market.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired
    ProductService productService;

    @GetMapping
    public List<ProductDto> getAllProducts() {
        return productService.getProducts();
    }

    @PostMapping
    public ResponseEntity<String> createProduct(@RequestBody ProductDto productDto) {
        productService.createProduct(productDto);
        return ResponseEntity.ok().body("Product has been created");
    }

    @PutMapping("/{id}/{name}")
    public ResponseEntity<String> updateProducts(@PathVariable ("id")Integer id,
                                                 @PathVariable("name") String name) {
        productService.updateProduct(id, name);
        return ResponseEntity.ok().body("Product has been updated");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable ("id")Integer id) {
        productService.deleteProduct(id);
        return ResponseEntity.ok().body("Product has been deleted");
    }
}

