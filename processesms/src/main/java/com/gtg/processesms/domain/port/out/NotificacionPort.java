package com.gtg.processesms.domain.port.out;

import com.gtg.processesms.application.dto.NotificacionEventDTO;

public interface NotificacionPort {
    void enviarEvento(NotificacionEventDTO evento);
}
