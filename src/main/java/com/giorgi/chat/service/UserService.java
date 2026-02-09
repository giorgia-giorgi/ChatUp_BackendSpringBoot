package com.giorgi.chat.service;

import com.giorgi.chat.dto.UserRequestDto;
import com.giorgi.chat.dto.UserResponseDto;
import com.giorgi.chat.entity.UserEntity;
import com.giorgi.chat.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {
    private UserRepository userRepository;

    // UserService prende come parametro UserRepository
    // String passerà come parametro UserRepositoryImpl
    // Com'è possibile se sto prendendo come parametro UserRepository e non UserRepositoryImpl?
    // Perché, per ereditarietà, è possibile passare qualsiasi implementazione di una determinata interfaccia
    // Stesso discorso per le classi, se un metodo prende come parametro un tipo A, è possibile passare come parametro
    // qualsiasi sottoclasse di A, ad esempio una classe B extends A
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Long save(UserRequestDto userRequestDto){
        UserEntity user = userRepository.save(userRequestDto.toEntity());
        return user.getId();
    }

    //le parentesi angolari indicano il passaggio di un tipo alla lista
    public List<UserResponseDto> getAll() {
        List<UserEntity> usersEntity = userRepository.findAll();
        List<UserResponseDto> usersDto = new ArrayList<>();

        for (UserEntity u : usersEntity){
           usersDto.add(u.toDto());
        }

        // return userRepository.findAll().stream().map(u -> u.toDto()).toList();
        return usersDto;
    }

    public void delete(Long userId) {
        userRepository.deleteById(userId);
    }
}
