package com.maurosanhueza.notification.infrastructure.messaging.kafka.consumer;

import com.maurosanhueza.notification.event.RequestMessageCreatedEvent;
import com.maurosanhueza.notification.service.MessageConsumerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

@Component
@Log4j2
public class MessageEventListener {

    private final MessageConsumerService messageConsumerService;

    public MessageEventListener(MessageConsumerService messageConsumerService) {
        this.messageConsumerService = messageConsumerService;
    }

    @KafkaListener(topics = "notification", groupId = "group-consumer", containerFactory = "kafkaListenerContainerFactory")
    public void consume(RequestMessageCreatedEvent event, Acknowledgment acknowledgment) {

        log.info("📥 Event received from Kafka: {}", event);
        messageConsumerService.process(event);
        acknowledgment.acknowledge();
    }
}