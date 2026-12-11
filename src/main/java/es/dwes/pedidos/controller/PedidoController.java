package es.dwes.pedidos.controller;

import es.dwes.pedidos.dto.PedidoRequest;
import es.dwes.pedidos.dto.PedidoResponse;
import es.dwes.pedidos.services.PedidoService;
import es.dwes.pedidos.models.Estado;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/pedidos")
public class PedidoController {

    private final PedidoService service;

    public PedidoController(PedidoService service) {
        this.service = service;
    }

    @GetMapping
    public List<PedidoResponse> todos() {
        return service.todos();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PedidoResponse crear(@Valid @RequestBody PedidoRequest req) {
        return service.crear(req);
    }

    @PatchMapping("/{id}/estado")
    public PedidoResponse estado(@PathVariable Long id, @RequestParam Estado valor) {
        return service.cambiarEstado(id, valor);
    }
}
