package com.gtg.notificationms.service;

import com.gtg.notificationms.request.config.RabbitMQConfig;
import com.gtg.notificationms.request.dto.NotificacionDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationConsumerService {
    private static final Logger logger = LoggerFactory.getLogger(NotificationConsumerService.class);

    @RabbitListener(queues = RabbitMQConfig.NOTIFICACION_QUEUE)
    public void recibirNotificacion(NotificacionDTO evento) {
        logger.info("\n[RabbitMQ] Mensaje recibido: {}", evento);

        StringBuilder mensaje = new StringBuilder();

        switch (evento.getTipoEvento()) {
            case "FORMATO_SUBIDO" -> {
                if (evento.getCoordinadoresEmail() != null && !evento.getCoordinadoresEmail().isEmpty()) {
                    for (String correoCoordinador : evento.getCoordinadoresEmail()) {
                        mensaje.append(String.format("""
                                        
                                        - Nuevo Formato A Subido
                                        De: sistema@unicauca.edu.co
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
                                De: sistema@unicauca.edu.co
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

            case "ANTEPROYECTO_SUBIDO" -> {
                mensaje.append(String.format("""
                - Nuevo Anteproyecto Subido
                De: sistema@unicauca.edu.co
                Para: %s (Jefe de Departamento)
                Docente: %s
                Título: %s

                """,
                        evento.getJefeDepartamentoEmail(),
                        evento.getDocenteEmail(),
                        evento.getTitulo()
                ));
            }

            case "EVALUADORES_ASIGNADOS" -> {
                if (evento.getEvaluadoresEmail() != null) {
                    for (String emailEval : evento.getEvaluadoresEmail()) {
                        mensaje.append(String.format("""
                        - Evaluación Asignada
                        De: sistema@unicauca.edu.co
                        Para: %s (Evaluador)
                        Título: %s

                        """,
                                emailEval,
                                evento.getTitulo()
                        ));
                    }
                }
            }

        }
        logger.info(mensaje.toString());
    }
}
