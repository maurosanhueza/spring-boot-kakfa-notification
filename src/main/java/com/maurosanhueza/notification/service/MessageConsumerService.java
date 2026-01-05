package com.maurosanhueza.notification.service;

import com.maurosanhueza.notification.event.RequestMessageCreatedEvent;
import lombok.extern.log4j.Log4j2;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
@Log4j2
public class MessageConsumerService{

    public void process(RequestMessageCreatedEvent event) {

        System.out.println(event.code());
        System.out.println(event.message());
        log.info("🧠 Processing request message {}", event.code());

    }
}