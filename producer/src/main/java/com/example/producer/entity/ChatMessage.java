package com.example.producer.entity;

import java.time.Instant;
import java.util.UUID;

public class ChatMessage {
    private String messageId;
    private String roomId;
    private String content;
    private String senderId;      // new
    private String senderName;    // new
    private Instant timestamp;

    public ChatMessage() {
        this.messageId = UUID.randomUUID().toString();
        this.timestamp = Instant.now();
    }

    // getters and setters for all fields
    public String getMessageId() { return messageId; }
    public void setMessageId(String messageId) { this.messageId = messageId; }

    public String getRoomId() { return roomId; }
    public void setRoomId(String roomId) { this.roomId = roomId; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getSenderId() { return senderId; }
    public void setSenderId(String senderId) { this.senderId = senderId; }

    public String getSenderName() { return senderName; }
    public void setSenderName(String senderName) { this.senderName = senderName; }

    public Instant getTimestamp() { return timestamp; }
    public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }
}
