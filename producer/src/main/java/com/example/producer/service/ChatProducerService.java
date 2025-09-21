package com.example.producer.service;

import com.example.producer.entity.ChatMessage;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class ChatProducerService {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public ChatProducerService(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());  // for Instant support
    }

    public void sendMessage(ChatMessage chatMessage) throws JsonProcessingException {
        // check for null sender info and add default if needed
        if (chatMessage.getSenderId() == null) chatMessage.setSenderId("anonymous");
        if (chatMessage.getSenderName() == null) chatMessage.setSenderName("Anonymous");

        String messageAsString = objectMapper.writeValueAsString(chatMessage);
        kafkaTemplate.send(chatMessage.getRoomId(), messageAsString);

        System.out.println("Message sent to room " + chatMessage.getRoomId() + ": " + messageAsString);
    }
}
