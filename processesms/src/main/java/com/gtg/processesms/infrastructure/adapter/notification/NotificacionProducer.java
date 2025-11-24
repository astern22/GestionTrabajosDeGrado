package com.gtg.processesms.infrastructure.adapter.notification;

import com.gtg.processesms.application.dto.NotificacionEventDTO;
import com.gtg.processesms.infrastructure.config.RabbitMQConfig;
import lombok.RequiredArgsConstructor;
import org.slf4j.*;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificacionProducer {
//    private static final Logger logger = LoggerFactory.getLogger(NotificacionProducer.class);
//    private final RabbitTemplate rabbitTemplate;
//
//    public void enviarEvento(NotificacionEventDTO evento) {
//        logger.info("Publicando evento RabbitMQ: {}", evento);
//        rabbitTemplate.convertAndSend(RabbitMQConfig.NOTIFICACION_QUEUE, evento);
//    }
}
