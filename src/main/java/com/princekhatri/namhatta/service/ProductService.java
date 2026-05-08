package com.princekhatri.namhatta.service;

import com.princekhatri.namhatta.model.Product;
import com.princekhatri.namhatta.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class ProductService {
    @Autowired
    ProductRepository productRepository;

    public List<Product> getAllProducts(){
        return this.productRepository.findAll();
    }

    public Product getProductById(int pId) {
        return this.productRepository.findById(pId).orElse(new Product());
    }

    public Product addProduct(Product product, MultipartFile imageFile) throws IOException {
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageData(imageFile.getBytes());
        product.setImageType(imageFile.getContentType());
        return productRepository.save(product);
    }

    public void deleteProduct(Product product){
        this.productRepository.delete(product);
    }

    public Product updateProduct(int pId, Product newProduct, MultipartFile imageFile) throws IOException {
        Optional<Product> optionalProduct = Optional.ofNullable(this.getProductById(pId));
        if(optionalProduct.isEmpty()) return null;
        Product prd = optionalProduct.get();
        if(!Objects.equals(prd.getId(), newProduct.getId())) return null;
        return this.addProduct(newProduct, imageFile);
    }
    @Transactional
    public List<Product> getProductsByKeyword(String keyword) {
        return this.productRepository.getProductsByKeyword(keyword);
    }
}
