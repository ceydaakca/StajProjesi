package com.example.stajprojesi.service;

import com.example.stajprojesi.entity.Product;
import com.example.stajprojesi.entity.Stock;
import com.example.stajprojesi.repository.ProductRepository;
import com.example.stajprojesi.repository.StockRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StockService {

    @Autowired
    private StockRepository stockRepository;

    @Autowired
    private ProductRepository productRepository;


    public List<Stock> getAllStocks(){
        return stockRepository.findAll();
    }
    public Stock addStock(Stock stock) {
        // Önce ürünün var olup olmadığını kontrol ediyoruz
        Long productId = stock.getProduct().getId();
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Ürün bulunamadı. ID: " + productId));

        // Stok kaydına ürünü atıyoruz ve kaydediyoruz
        stock.setProduct(product);
        return stockRepository.save(stock);
    }

    // Mevcut stok artırma metodu
    public Stock increaseStock(Long productId, int quantity) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Ürün bulunamadı. ID: " + productId));

        return stockRepository.findByProductId(productId)
                .map(stock -> {
                    stock.setQuantity(stock.getQuantity() + quantity);
                    return stockRepository.save(stock);
                })
                .orElseGet(() -> {
                    // Eğer stok yoksa yeni oluştur
                    Stock newStock = new Stock();
                    newStock.setProduct(product);
                    newStock.setQuantity(quantity);
                    return stockRepository.save(newStock);
                });
    }


    public Optional<Stock> getStockByProductId(Long productId) {
        return stockRepository.findByProductId(productId);
    }
}