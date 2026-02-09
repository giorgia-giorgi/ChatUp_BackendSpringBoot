package com.giorgi.chat.dto;

import com.giorgi.chat.entity.UserEntity;

//DTO (data Transfer Object) oggetti utilizzati per la comunicazione client server. Rappresentano il contratto tra il client ed il server.
public class UserRequestDto {
    private String name;

    public UserRequestDto(String name) {
        this.name = name;
    }


    public String getName() {
        return name;
    }



    // dtoToEntity converte l'oggetto di tipo UserRequestDto su cui viene chiamato questo metodo, in un oggetto di tipo UserEntity
    public UserEntity toEntity() {
        return new UserEntity(
                0L,
                this.name
        );
    }
}

