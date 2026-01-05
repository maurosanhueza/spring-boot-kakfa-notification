package com.maurosanhueza.notification.controller;

import com.maurosanhueza.notification.dto.RequestMessageDTO;
import com.maurosanhueza.notification.service.MessageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/messages")
public class MessageController {

    private final MessageService messageService;

    public MessageController(MessageService messageService){
        this.messageService = messageService;
    }

    @PostMapping
    public ResponseEntity sendMessage(@RequestBody RequestMessageDTO requestMessageDTO){
        this.messageService.sendMessage(requestMessageDTO);
        return ResponseEntity.accepted().build();
    }

}
