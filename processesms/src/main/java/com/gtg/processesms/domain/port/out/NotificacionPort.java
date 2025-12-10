package com.gtg.processesms.domain.port.out;

import com.gtg.processesms.application.dto.NotificacionDTO;

public interface NotificacionPort {
    void enviarEvento(NotificacionDTO evento);
}
