package com.videojuego.backend.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.videojuego.backend.dto.OrderRequest;
import com.videojuego.backend.model.Order;
import com.videojuego.backend.model.OrderDetail;
import com.videojuego.backend.service.OrderDetailService;
import com.videojuego.backend.service.OrderService;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    OrderService orderService;

    @Autowired
    OrderDetailService orderDetailService;

    @GetMapping
    public ResponseEntity<?> getOrder(){
        return ResponseEntity.ok().body(orderService.getOrders());
    }

    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody List<OrderRequest> orderRequests) {
        List<OrderDetail> orderDetails = orderRequests.stream()
                .map(orderRequest -> orderDetailService.createOrderDetail(orderRequest))
                .collect(Collectors.toList());

        Order order = orderService.createOrder(orderDetails);

        return ResponseEntity.status(HttpStatus.CREATED).body(order);
    }


}
