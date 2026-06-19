package com.videojuego.backend.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.videojuego.backend.model.Order;
import com.videojuego.backend.model.OrderDetail;
import com.videojuego.backend.model.User;
import com.videojuego.backend.repository.OrderRepository;
import com.videojuego.backend.repository.UserRepository;
import com.videojuego.backend.repository.VideoGameRepository;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userService;

    @Autowired
    private OrderDetailService orderDetailService;

    @Autowired
    private VideoGameRepository videoGameRepository;  // Suponiendo que tienes un repositorio de productos

    public Order createOrder(List<OrderDetail> orderDetails) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        User user = userService.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

    
        Order order = new Order();
        order.setUsuario(user);  
        order.setFecha(LocalDate.now());

        double total = 0;
        for (OrderDetail orderDetail : orderDetails) {
            total += orderDetail.getSubtotal();  // Sumar el subtotal de cada detalle de la orden
        }
        order.setTotal(total);  // Establecer el total calculado

        // Guardar el pedido en la base de datos
        order = orderRepository.save(order);  // Guardamos el pedido

        // Procesar los productos del pedido
        for (OrderDetail orderDetail : orderDetails) {
            orderDetail.setOrder(order); 
     
            orderDetailService.save(orderDetail);  // Usamos el servicio para guardar los detalles de la orden
        }

        // Retornar el pedido completo
        return order;
    }

    public List<Order> getOrders() {
        return orderRepository.findAll();
    }


}
