package es.dwes.pedidos.models;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.math.BigDecimal;

@Entity
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String cliente;
    private BigDecimal total;
    @Enumerated(EnumType.STRING)
    private Estado estado = Estado.RECIBIDO;

    protected Pedido() {
    }

    public Pedido(String cliente, BigDecimal total) {
        this.cliente = cliente;
        this.total = total;
    }

    public Long getId() { return id; }
    public String getCliente() { return cliente; }
    public BigDecimal getTotal() { return total; }
    public Estado getEstado() { return estado; }
    public void setEstado(Estado estado) { this.estado = estado; }
}
