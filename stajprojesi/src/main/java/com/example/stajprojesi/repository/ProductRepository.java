package com.example.stajprojesi.repository;

import com.example.stajprojesi.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Spring'in bu arayüzü yönetmesini sağlar
public interface ProductRepository extends JpaRepository<Product, Long> {
    // JpaRepository, Product varlığı ve birincil anahtar tipi Long için
    // kaydetme, bulma, silme gibi temel metotları otomatik olarak sağlar.
}