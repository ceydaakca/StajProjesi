package com.example.stajprojesi.controller;

import com.example.stajprojesi.entity.Product;
import com.example.stajprojesi.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController // Bu sınıfın bir REST Controller olduğunu belirtir
@RequestMapping("/products") // Tüm endpoint'lerin /products ile başlamasını sağlar
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping // GET /products isteğini karşılar.sunucudan veri çeker.
    //   /Product endpoint'ine GET isteği atıldığında ürün listesi döner.
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}") // GET /products/{id} isteğini karşılar
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        Optional<Product> product = productService.getProductById(id);
        return product.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping // POST /products endpoint'ine POST isteği atılır. Sunucuya yeni veri gönderir.
    public Product createProduct(@RequestBody @Valid Product product) { //@RequestBody JSON verisini java objesine map'ler.
        return productService.createProduct(product);
    }


    @PutMapping("/{id}") // PUT /products/{id} isteğini karşılar
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product product) {
        Product updatedProduct = productService.updateProduct(id, product);
        if (updatedProduct != null) {
            return ResponseEntity.ok(updatedProduct);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}") // DELETE /products/{id} isteğini karşılar
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }
}