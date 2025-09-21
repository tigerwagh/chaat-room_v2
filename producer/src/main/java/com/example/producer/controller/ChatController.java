package com.example.producer.controller;

import com.example.producer.entity.ChatMessage;
import com.example.producer.service.ChatProducerService;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/chat")
public class ChatController {

    private final ChatProducerService chatProducerService;

    public ChatController(ChatProducerService chatProducerService) {
        this.chatProducerService = chatProducerService;
    }

    @PostMapping("/send")
    public String sendMessage(@RequestBody ChatMessage chatMessage) throws JsonProcessingException {
        chatProducerService.sendMessage(chatMessage);
        return "Message sent to room " + chatMessage.getRoomId();
    }
}
