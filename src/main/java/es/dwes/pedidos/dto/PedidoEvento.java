package es.dwes.pedidos.dto;

import es.dwes.pedidos.models.Estado;
import es.dwes.pedidos.models.Pedido;

import java.math.BigDecimal;

public record PedidoEvento(String tipo, Long id, String cliente, BigDecimal total, Estado estado) {

    public static PedidoEvento creado(Pedido p){
        return new PedidoEvento("CREADO",p.getId(), p.getCliente(), p.getTotal(),
                p.getEstado());
    }

    public static PedidoEvento cambiado(Pedido p){
        return new PedidoEvento("ESTADO", p.getId(), p.getCliente(), p.getTotal(),
                p.getEstado());
    }

}
