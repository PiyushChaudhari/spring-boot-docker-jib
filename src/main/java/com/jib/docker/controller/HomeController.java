package com.jib.docker.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
public class HomeController {

    @GetMapping(value = {"/api/home"})
    public ResponseEntity<String> home(){
        return ResponseEntity.ok(LocalDateTime.now().toString());
    }
}
