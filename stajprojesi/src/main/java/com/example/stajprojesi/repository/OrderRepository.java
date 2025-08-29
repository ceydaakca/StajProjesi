package com.example.stajprojesi.repository;

import com.example.stajprojesi.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface OrderRepository extends JpaRepository <Order,Long> { //Bu repository'nin çalışacağı entity tipi(order)
//Spring Data JPA’nın sağladığı hazır CRUD fonksiyonlarını(Create,Read,Delete,Update..) kullanan bir interface’tir.
}
