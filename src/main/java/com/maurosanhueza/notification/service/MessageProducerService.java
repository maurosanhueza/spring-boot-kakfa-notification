package com.maurosanhueza.notification.service;

import com.maurosanhueza.notification.dto.RequestMessageDTO;
import com.maurosanhueza.notification.infrastructure.messaging.kafka.producer.MessageEventPublisher;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

@Service
@Log4j2
public class MessageProducerService {

    private final MessageEventPublisher messageEventPublisher;

    public MessageProducerService(MessageEventPublisher messageEventPublisher){
        this.messageEventPublisher = messageEventPublisher;
    }

    public void sendMessage(RequestMessageDTO requestMessageDTO){
        messageEventPublisher.sendMessage(requestMessageDTO);
    }

}
