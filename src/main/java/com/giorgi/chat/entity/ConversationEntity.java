package com.giorgi.chat.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "conversation")
public class ConversationEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private long idUser1;
    private long idUser2;
    private long idGroup;


    public ConversationEntity(long id, long idUser1, long idUser2, long idGroup) {
        this.id = id;
        this.idUser1 = idUser1;
        this.idUser2 = idUser2;
        this.idGroup = idGroup;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getIdUser1() {
        return idUser1;
    }

    public void setIdUser1(long idUser1) {
        this.idUser1 = idUser1;
    }

    public long getIdUser2() {
        return idUser2;
    }

    public void setIdUser2(long idUser2) {
        this.idUser2 = idUser2;
    }

    public long getIdGroup() {
        return idGroup;
    }

    public void setIdGroup(long idGroup) {
        this.idGroup = idGroup;
    }
}
