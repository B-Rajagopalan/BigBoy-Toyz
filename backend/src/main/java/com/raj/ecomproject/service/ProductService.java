package com.raj.ecomproject.service;

import com.raj.ecomproject.model.Product;
import com.raj.ecomproject.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    ProductRepository repository;

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    public Product getProductById(int id) {
        return repository.findById(id).orElse(new Product());
    }

    public Product addProduct(Product product, MultipartFile imageFile) throws IOException {
        setImageData(product, imageFile);
        return repository.save(product);
    }

    public void updateProduct(int id, Product product, MultipartFile imageFile) throws IOException {
        setImageData(product, imageFile);
        repository.save(product);
    }

    public void deleteProduct(int id) {
        repository.deleteById(id);
    }

    public List<Product> searchProducts(String keyword) {
        return repository.searchProducts(keyword);
    }

    // utils
    public void setImageData(Product product, MultipartFile imageFile) throws IOException {
        try {
            product.setImageName(imageFile.getOriginalFilename());
            product.setImageType(imageFile.getContentType());
            product.setImageData(imageFile.getBytes());
        }
        catch (IOException e) {
            throw new IOException("Error while uploading image. Please try again.");
        }
    }
}
