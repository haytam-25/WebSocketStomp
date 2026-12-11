package es.dwes.pedidos.services;

import es.dwes.pedidos.dto.PedidoEvento;
import es.dwes.pedidos.dto.PedidoRequest;
import es.dwes.pedidos.dto.PedidoResponse;
import es.dwes.pedidos.exceptions.PedidoNotFoundException;
import es.dwes.pedidos.exceptions.TransicionInvalidaException;
import es.dwes.pedidos.models.Estado;
import es.dwes.pedidos.models.Pedido;
import es.dwes.pedidos.repository.PedidoRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Proyecto base del W4. El servicio funciona, pero todavía NO avisa a nadie.
 * En el laboratorio le añadirás ApplicationEventPublisher y publicarás un PedidoEvento en crear y cambiarEstado.
 */
@Service
public class PedidoService {

    private final PedidoRepository repo;
    private final ApplicationEventPublisher eventos;

    public PedidoService(PedidoRepository repo, ApplicationEventPublisher eventos) {
        this.repo = repo;
        this.eventos = eventos;
    }

    @Transactional
    public PedidoResponse crear(PedidoRequest req) {
        Pedido p = repo.save(new Pedido(req.cliente(), req.total()));


        eventos.publishEvent(PedidoEvento.creado(p));
        return PedidoResponse.of(p);
    }

    @Transactional
    public PedidoResponse cambiarEstado(Long id, Estado nuevo) {
        Pedido p = repo.findById(id).orElseThrow(() -> new PedidoNotFoundException(id));
        if (nuevo.ordinal() <= p.getEstado().ordinal())
            throw new TransicionInvalidaException(p.getEstado(), nuevo);
        p.setEstado(nuevo);
        eventos.publishEvent(PedidoEvento.cambiado(p));
        return PedidoResponse.of(p);
    }

    @Transactional(readOnly = true)
    public List<PedidoResponse> todos() {

        return repo.findAll().stream().map(PedidoResponse::of).toList();

    }
}
