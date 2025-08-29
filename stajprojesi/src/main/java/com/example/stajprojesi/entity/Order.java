package com.example.stajprojesi.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
public class Order{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  //Birincil anahtar(primary key) otomatik olarak database tarafından üretilmesini sağlar.
    private Long id;
    private int quantity;
    private LocalDateTime orderDate;



    @ManyToOne  //Birden çok sipariş(order) bir ürünle(product) ilişkilendirilebilir.Çoktan-Bire
    @JoinColumn(name = "product_id" , nullable = false)  //@JoinClomn iki tablo arasındaki ilişkiyi kurar.
    private Product product;

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }


    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }



    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


}