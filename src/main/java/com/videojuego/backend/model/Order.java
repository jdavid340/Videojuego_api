package com.videojuego.backend.model;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "pedidos")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private User user;

    private LocalDate fecha;

    private Double total;



    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderDetail> detalles;

    public Order() {
    }

    public Order(User user, LocalDate fecha, Double total, List<OrderDetail> detalles) {
        this.user = user;
        this.fecha = fecha;
        this.total = total;
        this.detalles = detalles;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public User getUsuario() {
        return user;
    }

    public void setUsuario(User user) {
        this.user = user;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public List<OrderDetail> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<OrderDetail> detalles) {
        this.detalles = detalles;
    }


}
