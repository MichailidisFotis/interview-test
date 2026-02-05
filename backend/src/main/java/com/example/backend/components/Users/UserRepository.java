package com.example.backend.components.Users;

import org.springframework.http.ResponseEntity;

public interface UserRepository {


    ResponseEntity<Object> getAll();
    ResponseEntity<Object>create(User user);
    ResponseEntity<Object> delete(String Id);
    ResponseEntity<Object> getById(String Id);

;}
