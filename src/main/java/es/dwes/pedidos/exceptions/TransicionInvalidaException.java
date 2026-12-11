package es.dwes.pedidos.exceptions;

import es.dwes.pedidos.models.Estado;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class TransicionInvalidaException extends RuntimeException {

    public TransicionInvalidaException(Estado actual, Estado nuevo) {
        super("Un pedido " + actual + " no puede pasar a " + nuevo);
    }
}
