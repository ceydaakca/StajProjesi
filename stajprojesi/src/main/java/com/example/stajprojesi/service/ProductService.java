package com.example.stajprojesi.service;

import com.example.stajprojesi.entity.Product;
import com.example.stajprojesi.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service // Bu sınıfın bir Spring Service olduğunu belirtir
public class ProductService {

    @Autowired // ProductRepository'nin bir örneğini otomatik olarak enjekte eder
    private ProductRepository productRepository;

    public List<Product> getAllProducts() { //Dışarıdan çağrıldığında tüm ürünlerin listesini döner.
        return productRepository.findAll();
    }

    public Product createProduct(Product product) {
        if (product.getPrice() <= 0) {
            throw new IllegalArgumentException("Fiyat pozitif olmalıdır");
        }
        return productRepository.save(product);
    }


    public Optional<Product> getProductById(Long id) { //Id'ye göre ürün yazılmak için.
        return productRepository.findById(id);
        //http://localhost:8080/products/1 (id=1 ürününü getirir)
        //http://localhost:8080/products/99 (yoksa 404 Not Found döner)
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
        //Ürün silmek içindir.Eğer HTTP metodu DELETE, URL: http://localhost:8080/products/1 Eğer ürün bulundu ve silindiyse → 204 No Content
    }

    // Ürün güncelleme metodu
    public Product updateProduct(Long id, Product updatedProduct) {
        return productRepository.findById(id)
                .map(product -> {
                    product.setName(updatedProduct.getName());
                    product.setPrice(updatedProduct.getPrice());
                    return productRepository.save(product);
                })
                .orElse(null); // veya özel bir hata fırlatın

    }

    //map(...) >> Eğer ürün bulunursa güncelleme yapılır.
    //Güncelleme'de HTTP metodu PUT. URL: http://localhost:8080/products/1
}