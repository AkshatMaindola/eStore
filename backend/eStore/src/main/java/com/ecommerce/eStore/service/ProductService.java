package com.ecommerce.eStore.service;

import java.io.IOException;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ecommerce.eStore.modules.Product;
import com.ecommerce.eStore.repo.ProductRepo;

@Service
public class ProductService {

    private final ProductRepo repo;

    ProductService (ProductRepo repo){
        this.repo = repo;
    }

    public List<Product> getAllProduct() {
        return repo.findAll();
    }

    public Product getProductById(int prodId) {
        return repo.findById(prodId).orElse(null);
    }

    public Product addProduct(Product product, MultipartFile imageFile) throws IOException {
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageType(imageFile.getContentType());
        product.setImageData(imageFile.getBytes());
        return repo.save(product);
    }
    
    public Product updateProduct(int prodId, Product product, MultipartFile imageFile) throws IOException {
        product.setImageData(imageFile.getBytes());
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageType(imageFile.getContentType());
        return repo.save(product);
        
    }

    public void deleteProductById(int prodId) {
        repo.deleteById(prodId);
    }
    
    public List<Product> searchProduct(String keyword) {
        return repo.searchProduct(keyword);
    }
    
}
