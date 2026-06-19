package com.videojuego.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.videojuego.backend.model.Order;

public interface OrderRepository extends JpaRepository<Order,Long> {

}
