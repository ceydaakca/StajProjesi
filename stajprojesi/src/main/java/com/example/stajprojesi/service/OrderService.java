package com.example.stajprojesi.service;

import com.example.stajprojesi.entity.Order;
import com.example.stajprojesi.entity.Product;
import com.example.stajprojesi.entity.Stock;
import com.example.stajprojesi.repository.OrderRepository;
import com.example.stajprojesi.repository.ProductRepository;
import com.example.stajprojesi.repository.StockRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private StockRepository stockRepository;

    @Transactional
    public Order createOrder(Long productId, int quantity) {
        // Ürünü bul
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Ürün Bulunamadı!"));

        // Stok kaydını bul (ürün üzerinden)
        Stock stock = stockRepository.findByProductId(productId)
                .orElseThrow(() -> new RuntimeException("Stok Bilgisi Bulunamadı!"));

        // Yeterli stok var mı?
        if (stock.getQuantity() < quantity) {
            throw new RuntimeException("Yetersiz Stok");
        }

        // Stok güncelle
        stock.setQuantity(stock.getQuantity() - quantity);
        stockRepository.save(stock);

        // Sipariş oluştur
        Order order = new Order();
        order.setProduct(product);
        order.setQuantity(quantity);
        order.setOrderDate(LocalDateTime.now());
        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}
