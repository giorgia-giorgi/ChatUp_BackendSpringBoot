package com.giorgi.chat.entity;
import com.giorgi.chat.dto.UserResponseDto;
import jakarta.persistence.*;

@Entity
@Table(name = "message")
public class MessageEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private long idUser;
    private long idConversation;
    private String text;
    private String image;
    private long timestamp;
    private boolean read;

    public MessageEntity(long id, long idUser, long idConversation, String text, String image, long timestamp, boolean read) {
        this.id = id;
        this.idUser = idUser;
        this.idConversation = idConversation;
        this.text = text;
        this.image = image;
        this.timestamp = timestamp;
        this.read = read;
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

    public long getIdConversation() {
        return idConversation;
    }

    public void setIdConversation(long idConversation) {
        this.idConversation = idConversation;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public boolean isRead() {
        return read;
    }

    public void setRead(boolean read) {
        this.read = read;
    }
}
