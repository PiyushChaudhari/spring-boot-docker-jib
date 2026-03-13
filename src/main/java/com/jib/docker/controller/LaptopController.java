package com.jib.docker.controller;

import com.jib.docker.entity.Laptop;
import com.jib.docker.repository.LaptopRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/laptops")
public class LaptopController {

    private final LaptopRepository laptopRepository;

    public LaptopController(LaptopRepository laptopRepository){
        this.laptopRepository = laptopRepository;
    }

    @GetMapping
    public ResponseEntity<List<Laptop>> list(){
        return ResponseEntity.ok(laptopRepository.findAll());
    }

    @PostMapping
    public ResponseEntity<Laptop> create(@RequestBody Laptop laptop){
        return ResponseEntity.status(HttpStatus.CREATED).body(laptopRepository.save(laptop));
    }
}
