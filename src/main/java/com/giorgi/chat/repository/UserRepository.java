package com.giorgi.chat.repository;

import com.giorgi.chat.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


// JPA darà un'implementazione a UserRepository fornendogli i metodi CRUD (save etc.)
// Facciamo finta che questa implementazione si chiami UserRepositoryImpl
public interface UserRepository extends JpaRepository<UserEntity, Long> {

}