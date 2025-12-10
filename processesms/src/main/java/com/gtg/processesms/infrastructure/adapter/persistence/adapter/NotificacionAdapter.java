package com.gtg.processesms.infrastructure.adapter.persistence.adapter;

import com.gtg.processesms.application.dto.NotificacionDTO;
import com.gtg.processesms.domain.port.out.NotificacionPort;
import com.gtg.processesms.infrastructure.adapter.notification.NotificacionProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class NotificacionAdapter implements NotificacionPort {
    private final NotificacionProducer producer;

    @Override
    public void enviarEvento(NotificacionDTO evento) {
        producer.enviarEvento(evento);
    }
}
