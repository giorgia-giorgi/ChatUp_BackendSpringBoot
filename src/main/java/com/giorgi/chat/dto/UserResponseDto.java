package com.giorgi.chat.dto;

//DTO (data Transfer Object) oggetti utilizzati per la comunicazione client server. Rappresentano il contratto tra il client ed il server.
public class UserResponseDto {
    private String name;
    private Long id;

    public UserResponseDto(String name, Long id) {
        this.name = name;
        this.id = id;
    }


    public String getName() {
        return name;
    }

    public Long getId() {
        return id;
    }

}

