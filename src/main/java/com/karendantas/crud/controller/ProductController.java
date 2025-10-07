package com.karendantas.crud.controller;

import com.karendantas.crud.dto.Product;
import com.karendantas.crud.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping
    public ResponseEntity<List<Product>> getProducts(){
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(productService.getAllProducts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable long id){
        Product product = productService.getProductById(id);

        if (product == null) return ResponseEntity.notFound().build();
        else {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(product);
        }
    }

    @GetMapping("/search")
    public ResponseEntity<Product> searchProduct(@RequestParam String name){
        Product product = productService.getProductByName(name);
        if (product == null) return ResponseEntity.notFound().build();
        else {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(product);
        }
    }

    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product){
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(productService.createProduct((product)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<List<Product>> updateProduct(@RequestBody Product product){
        List<Product> products = productService.updateProduct(product);
        if (products == null) return ResponseEntity.notFound().build();
        else {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(products);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<List<Product>> deleteProduct(@PathVariable long id){
        List<Product> products = productService.deleteProduct(id);

        if (products == null) return ResponseEntity.notFound().build();
        else {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(products);
        }
    }
}
