package es.dwes.pedidos;

import es.dwes.pedidos.dto.PedidoEvento;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
public class NotificadorPedidos {

    private final SimpMessagingTemplate stomp;

    public NotificadorPedidos(SimpMessagingTemplate stomp){
        this.stomp=stomp;
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void avisar (PedidoEvento e){
        stomp.convertAndSend("/topic/pedidos", e);
    }

}
