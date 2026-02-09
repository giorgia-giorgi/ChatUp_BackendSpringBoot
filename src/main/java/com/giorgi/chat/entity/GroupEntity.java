package com.giorgi.chat.entity;

import com.giorgi.chat.dto.UserResponseDto;
import jakarta.persistence.*;
@Entity
@Table(name = "group")
public class GroupEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String name;

    public GroupEntity(){}

    public GroupEntity(Long id, String name){
        this.id = id;
        this.name = name;}

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

}

