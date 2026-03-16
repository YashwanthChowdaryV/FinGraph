package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "messages")
public class Message {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long senderId;

    private Long receiverId;

    @Column(length = 2000)
    private String content;

    private boolean readStatus;

    private LocalDateTime timestamp;


    public Message() {
    }


    @PrePersist
    public void prePersist() {

        this.timestamp = LocalDateTime.now();

        if (!this.readStatus)
            this.readStatus = false;

    }


    // ---------- GETTERS ----------

    public Long getId() {
        return id;
    }


    public Long getSenderId() {
        return senderId;
    }


    public void setSenderId(Long senderId) {
        this.senderId = senderId;
    }


    public Long getReceiverId() {
        return receiverId;
    }


    public void setReceiverId(Long receiverId) {
        this.receiverId = receiverId;
    }


    public String getContent() {
        return content;
    }


    public void setContent(String content) {
        this.content = content;
    }


    public boolean isReadStatus() {
        return readStatus;
    }


    public void setReadStatus(boolean readStatus) {
        this.readStatus = readStatus;
    }


    public LocalDateTime getTimestamp() {
        return timestamp;
    }


    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

}