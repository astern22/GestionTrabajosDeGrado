package com.gtg.notificationms.service;

import com.gtg.notificationms.request.config.RabbitMQConfig;
import com.gtg.notificationms.request.dto.FormatoNotificacionDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationConsumerService {
    private static final Logger logger = LoggerFactory.getLogger(NotificationConsumerService.class);

    @RabbitListener(queues = RabbitMQConfig.NOTIFICACION_QUEUE)
    public void recibirNotificacion(FormatoNotificacionDTO evento) {
        logger.info("\n[RabbitMQ] Mensaje recibido: {}", evento);

        StringBuilder mensaje = new StringBuilder();

        switch (evento.getTipoEvento()) {
            case "FORMATO_SUBIDO" -> {
                if (evento.getCoordinadoresEmail() != null && !evento.getCoordinadoresEmail().isEmpty()) {
                    for (String correoCoordinador : evento.getCoordinadoresEmail()) {
                        mensaje.append(String.format("""
                                        
                                        - Nuevo Formato A Subido
                                        De: sistema@fiet.edu.co
                                        Para: %s (Coordinador)
                                        Asunto: Nuevo formato recibido
                                        Cuerpo: Se ha subido el formato '%s' por el docente %s.
                                        
                                        """,
                                correoCoordinador,
                                evento.getTitulo(),
                                evento.getDocenteEmail()
                        ));
                    }
                } else {
                    mensaje.append("⚠️ No hay coordinadores registrados para enviar la notificación.\n");
                }
            }

            case "FORMATO_EVALUADO" -> {
                mensaje.append(String.format("""
                                - Evaluación de Formato A
                                De: sistema@fiet.edu.co
                                Para: %s, %s
                                Asunto: Evaluación completada
                                Cuerpo: El formato '%s' ha sido evaluado por el coordinador. 
                                Decisión: %s
                                """,
                        evento.getDocenteEmail(),
                        evento.getEstudiantesEmail(),
                        evento.getTitulo(),
                        "Ver detalle en el sistema"
                ));
            }
        }
        logger.info(mensaje.toString());
    }
}
