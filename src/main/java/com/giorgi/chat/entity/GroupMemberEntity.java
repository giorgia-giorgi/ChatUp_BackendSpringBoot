package com.giorgi.chat.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "group_member")
public class GroupMemberEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private long idGroup;
    private long idUser;

    public GroupMemberEntity(){}

    public GroupMemberEntity(long id, long idGroup, long idUser) {
        this.id = id;
        this.idGroup = idGroup;
        this.idUser = idUser;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getIdGroup() {
        return idGroup;
    }

    public void setIdGroup(long idGroup) {
        this.idGroup = idGroup;
    }

    public long getIdUser() {
        return idUser;
    }

    public void setIdUser(long idUser) {
        this.idUser = idUser;
    }


}
