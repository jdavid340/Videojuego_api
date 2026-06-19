package com.videojuego.backend.dto;

public class OrderRequest {
    private String name;
    private Integer cantidad;
    private Double subtotal;

    public OrderRequest(Integer cantidad, String name) {
        this.cantidad = cantidad;
        this.name = name;
        this.subtotal=0.0;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(Double subtotal) {
        this.subtotal = subtotal;
    }

    public void calculateSubtotal(Double price) {
        this.subtotal = price * this.cantidad;
    }
}
