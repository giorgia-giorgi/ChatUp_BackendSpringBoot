package com.giorgi.chat.dto;

public class LoginResponseDto {
    private Long identifier;

    public LoginResponseDto(Long identifier) {
       this.identifier = identifier;
    }


    public Long getIdentifier() {
        return identifier;
    }

}

