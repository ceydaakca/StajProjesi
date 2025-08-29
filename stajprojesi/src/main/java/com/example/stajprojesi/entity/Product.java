package com.example.stajprojesi.entity;  //entity katmanı veritabanındaki tabloları temsil eder.

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Positive;


@Entity //Bu anotasyon, sınıfın bir veritabanı tablosu ile eşleştirileceğini belirtir.
public class Product {

    @Id //Veritabanında her satırın benzersiz olarak tanımlanmasını sağlar.id'nin birincil anahtar olduğunu belirtir.
    @GeneratedValue(strategy = GenerationType.IDENTITY) //id alanının değerinin otomatik olarak veritabanı tarafından üretilmesini sağlar.
    private Long id;
    private String name;
    private Double price;


    public Product(String name, Double price) {
        this.name = name;
        this.price = price;
    }

    public Product() {
    }
    @Positive(message = "Fiyat pozitif olmalıdır")

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
}

//Bu sınıf, product tablosunun java karşılığıdır.