package com.giorgi.chat.entity;

import com.giorgi.chat.dto.UserResponseDto;
import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String name;

    public UserEntity(){}

    public UserEntity(Long id, String name){
        this.id = id;
        this.name = name;}

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public UserResponseDto toDto() {
        return new UserResponseDto(
                this.name,
                this.id
        );
    }
}