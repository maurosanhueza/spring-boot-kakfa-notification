package com.maurosanhueza.notification.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.maurosanhueza.notification.dto.RequestMessageDTO;
import com.maurosanhueza.notification.event.RequestMessageCreatedEvent;
import lombok.extern.log4j.Log4j2;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@Log4j2
public class MessageService {

    private static final String TOPIC = "notification";
    private KafkaTemplate<String, RequestMessageCreatedEvent> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public MessageService(KafkaTemplate<String, RequestMessageCreatedEvent> kafkaTemplate, ObjectMapper objectMapper){
        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = objectMapper;
    }

    public void sendMessage(RequestMessageDTO requestMessageDTO){
        RequestMessageCreatedEvent requestMessageCreatedEvent = new RequestMessageCreatedEvent(
                requestMessageDTO.message(), requestMessageDTO.code()
        );
        kafkaTemplate.send(TOPIC, requestMessageCreatedEvent);
    }
}
