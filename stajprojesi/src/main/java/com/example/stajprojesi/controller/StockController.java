package com.example.stajprojesi.controller;

import com.example.stajprojesi.entity.Stock;
import com.example.stajprojesi.service.StockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/stocks")
public class StockController {

    @Autowired
    private StockService stockService;

    // Tüm stokları listele
    @GetMapping
    public List<Stock> getAllStocks() {
        return stockService.getAllStocks();
    }

    // Belirli ürünün stokunu getir
    @GetMapping("/{productId}")
    public ResponseEntity<Stock> getStockByProductId(@PathVariable Long productId) {
        Optional<Stock> stock = stockService.getStockByProductId(productId);
        return stock.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /stocks/increase
    @PostMapping("/increase")
    public Stock increaseStock(@RequestParam Long productId, @RequestParam int quantity) {
        return stockService.increaseStock(productId, quantity);

    }

}

