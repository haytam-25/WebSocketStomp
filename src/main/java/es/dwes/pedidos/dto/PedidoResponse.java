package es.dwes.pedidos.dto;

import es.dwes.pedidos.models.Estado;
import es.dwes.pedidos.models.Pedido;

import java.math.BigDecimal;

public record PedidoResponse(Long id, String cliente, BigDecimal total, Estado estado) {

    public static PedidoResponse of(Pedido p) {
        return new PedidoResponse(p.getId(), p.getCliente(), p.getTotal(), p.getEstado());
    }
}
