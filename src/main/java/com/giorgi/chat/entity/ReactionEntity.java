package com.giorgi.chat.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "reaction")
public class ReactionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private long idUser;
    private long idMessage;
    private String emoji;
    private long timestamp;

    public ReactionEntity(long timestamp, String emoji, long idMessage, long idUser, long id) {
        this.timestamp = timestamp;
        this.emoji = emoji;
        this.idMessage = idMessage;
        this.idUser = idUser;
        this.id = id;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getIdUser() {
        return idUser;
    }

    public void setIdUser(long idUser) {
        this.idUser = idUser;
    }

    public long getIdMessage() {
        return idMessage;
    }

    public void setIdMessage(long idMessage) {
        this.idMessage = idMessage;
    }

    public String getEmoji() {
        return emoji;
    }

    public void setEmoji(String emoji) {
        this.emoji = emoji;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
}

