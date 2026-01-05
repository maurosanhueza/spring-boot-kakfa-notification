package com.maurosanhueza.notification.api.controller;

import com.maurosanhueza.notification.dto.RequestMessageDTO;
import com.maurosanhueza.notification.service.MessageProducerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/messages")
public class MessageController {

    private final MessageProducerService messageProducerService;

    public MessageController(MessageProducerService messageProducerService){
        this.messageProducerService = messageProducerService;
    }

    @PostMapping
    public ResponseEntity sendMessage(@RequestBody RequestMessageDTO requestMessageDTO){
        this.messageProducerService.sendMessage(requestMessageDTO);
        return ResponseEntity.accepted().build();
    }

}
