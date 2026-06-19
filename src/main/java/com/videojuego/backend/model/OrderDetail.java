package com.videojuego.backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;


@Entity
@Table(name = "pedido_detalle")
public class OrderDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "pedido_id")
    private Order order;

    @ManyToOne
    @JoinColumn(name = "videojuego_id")
    private VideoGame videogame;

    private Integer cantidad;

    @Column(name = "precio_unitario", nullable = false)
    private Double precioUnitario;

    public OrderDetail() {
    }

    public OrderDetail(VideoGame videogame, Integer cantidad) {
        this.videogame = videogame;
        this.cantidad = cantidad;
        this.precioUnitario = videogame.getPrice();
    }

    // Método para calcular subtotal (no persistido)
    @Transient
    public Double getSubtotal() {
        return precioUnitario * cantidad;
    }

    // Getters y Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public VideoGame getVideojuego() {
        return videogame;
    }

    public void setVideojuego(VideoGame videojuego) {
        this.videogame = videojuego;
        this.precioUnitario = videojuego.getPrice();
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser positiva");
        }
        this.cantidad = cantidad;
    }

    public Double getPrecioUnitario() {
        return precioUnitario;
    }
}
