package com.princekhatri.namhatta.controller;

import com.princekhatri.namhatta.model.Product;
import com.princekhatri.namhatta.service.ProductService;
import org.apache.coyote.Response;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class ProductController {
    @Autowired
    ProductService productService;
    @GetMapping("/")
    public ResponseEntity<String> greet(){
        return new ResponseEntity("Hare Krishna, Chant names of hari with devotion and purchase me, - Nityananda pr", HttpStatus.OK);
    }

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getProducts(){
        List<Product> products = this.productService.getAllProducts();
        if (products!=null)
            return new ResponseEntity(products,HttpStatus.OK);

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/products/search")
    public ResponseEntity<List<Product>> getProductsByKeyword(@RequestParam String keyword){
//        System.out.println("Serching with keyword: "+keyword);
        List<Product> products = this.productService.getProductsByKeyword(keyword);
//        System.out.println(products);
        if(products==null) return new ResponseEntity(HttpStatus.NOT_FOUND);

        return new ResponseEntity<>(products, HttpStatus.OK);
    }

    @GetMapping("/product/{pId}")
    public ResponseEntity<Product> getProduct(@PathVariable int pId){
        Product prd = this.productService.getProductById(pId);
        if(prd == null) return new ResponseEntity<>(HttpStatus.NOT_FOUND);

        return new ResponseEntity<>(prd,HttpStatus.OK);
    }
    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestPart Product product, @RequestPart MultipartFile imageFile){
        try{

            Product prd = this.productService.addProduct(product,imageFile);
            return new ResponseEntity<>(prd, HttpStatus.OK);
        }
        catch (Exception e){
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @GetMapping("/product/{pId}/image")
    public ResponseEntity<byte[]> getImageByProductId(@PathVariable Integer pId){
        Product prd = this.productService.getProductById(pId);
        byte[] imageFile = prd.getImageData();
        return ResponseEntity.ok()
                .contentType(MediaType.valueOf(prd.getImageType()))
                .body(imageFile);
    }

    


    @DeleteMapping("/product/{pId}")
    public ResponseEntity<?> deleteProductById(@PathVariable Integer pId){
        Product prd = this.productService.getProductById(pId);

        this.productService.deleteProduct(prd);
        return new ResponseEntity(HttpStatus.OK);
    }

    @PutMapping("/product/{pId}")
    public ResponseEntity<?> updateProductById(@PathVariable int pId, @RequestPart Product product, @RequestPart MultipartFile imageFile){
        Product product1 = null;
        try{
            product1 = this.productService.updateProduct(pId, product,imageFile);
        }
        catch (Exception e){
            return new ResponseEntity(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if(product1==null) return new ResponseEntity<>(HttpStatus.NOT_FOUND);

        return new ResponseEntity<>(product1, HttpStatus.OK);

    }


}
