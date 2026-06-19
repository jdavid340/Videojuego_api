package com.videojuego.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.videojuego.backend.model.OrderDetail;

public interface OrderDetailRepository extends JpaRepository<OrderDetail, Integer> {
}
