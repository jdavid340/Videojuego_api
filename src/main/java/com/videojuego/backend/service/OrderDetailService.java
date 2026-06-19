package com.videojuego.backend.service;

import com.videojuego.backend.dto.OrderRequest;
import com.videojuego.backend.model.OrderDetail;
import com.videojuego.backend.model.VideoGame;
import com.videojuego.backend.repository.OrderDetailRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderDetailService {

    @Autowired
    OrderDetailRepository orderDetailRepository;

    @Autowired
    VideoGameService videoGameService;

    public OrderDetail save(OrderDetail orderDetail) {
        return orderDetailRepository.save(orderDetail);
    }

    public OrderDetail createOrderDetail(OrderRequest orderRequest) {

        VideoGame videoGame = videoGameService.findByName(orderRequest.getName())
                .orElseThrow(() -> new RuntimeException("Videojuego no encontrado"));;


        return new OrderDetail(videoGame, orderRequest.getCantidad());
    }
}
