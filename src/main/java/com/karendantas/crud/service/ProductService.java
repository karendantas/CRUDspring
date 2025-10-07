package com.karendantas.crud.service;

import com.karendantas.crud.dto.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    private List<Product> products = new ArrayList<Product>();

    public List<Product> getAllProducts() {
        return this.products;
    }

    public Product getProductById(long id) {
        Product productFinded = null;
        for (Product product : products) {
            if (product.id == id) productFinded = product;
        }
        return productFinded;
    }

    public Product getProductByName(String name) {
        Product productFinded = null;
        for (Product product : products) {
            if (product.name.equals(name)) productFinded = product;
        }
        return productFinded;
    }

    public Product createProduct(Product product) {
        products.add(product);
        return product;
    }

    public List<Product> updateProduct(Product productUpdated) {
        Product productToUpdate = null;
        for(Product product : products){
            if(product.id == productUpdated.id){
                productToUpdate = product;
            }
        };

        products.remove(productToUpdate);
        products.add(productUpdated);

        return productToUpdate != null ? products : null;
    }

    public List<Product> deleteProduct(long id) {
        Product productToDelete = null;
        for (Product product : products) {
            if (product.id == id) productToDelete = product;
        }
        products.remove(productToDelete);

        return productToDelete != null ? products : null;
    }
}