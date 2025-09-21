package com.example.consumer.service;

import com.example.consumer.entity.ChatMessage;
import com.example.consumer.repository.ChatMessageRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;  // for Instant
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class ChatConsumerService {

    private final ChatMessageRepository chatMessageRepository;
    private final ObjectMapper objectMapper;

    public ChatConsumerService(ChatMessageRepository chatMessageRepository) {
        this.chatMessageRepository = chatMessageRepository;
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule()); // to parse Instant
    }

    // Listen to all chat-room-* topics dynamically
    @KafkaListener(topicPattern = "chat-room-.*", groupId = "chat-group")
    public void consume(String message) {
        try {
            // Convert JSON string from Producer to ChatMessage object
            ChatMessage chatMessageObj = objectMapper.readValue(message, ChatMessage.class);

            System.out.println("✅ Received message in room "
                    + chatMessageObj.getRoomId() + ": " + chatMessageObj.getContent());

            // Save to MongoDB
            chatMessageRepository.save(chatMessageObj);

        } catch (Exception e) {
            System.err.println("❌ Failed to process message: " + message);
            e.printStackTrace();
        }
    }
}
