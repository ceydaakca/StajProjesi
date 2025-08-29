package com.example.stajprojesi.repository;

import com.example.stajprojesi.entity.Product;
import com.example.stajprojesi.entity.Stock;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface StockRepository extends JpaRepository<Stock,Long> { //Buradaki Long bu entity'nin primary key türünü belirtir.
    Optional<Stock> findByProduct(Product product);
    Optional<Stock> findByProductId(Long productId);
}
//Veritabanıyla ilgili CRUD (Create, Read, Update, Delete) işlemlerini yapacak.

