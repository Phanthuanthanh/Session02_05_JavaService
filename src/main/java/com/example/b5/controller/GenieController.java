package com.example.b5.controller;

import com.example.b5.model.entity.*;
import com.example.b5.service.GenieService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/genie")
public class GenieController {

    @Autowired
    private GenieService genieService;

    @PostMapping("/wishes/job")
    public ResponseEntity<String> makeJobWish(@Valid @RequestBody JobWish wish) {
        return new ResponseEntity<>(genieService.makeJobWish(wish), HttpStatus.CREATED);
    }

    @PutMapping("/wishes/appearance")
    public ResponseEntity<String> makeAppearanceWish(@Valid @RequestBody AppearanceWish wish) {
        return ResponseEntity.ok(genieService.makeAppearanceWish(wish));
    }

    @GetMapping("/wishes/wisdom")
    public ResponseEntity<String> makeWisdomWish() {
        return ResponseEntity.ok(genieService.makeWisdomWish());
    }

    @GetMapping("/history")
    public ResponseEntity<List<WishLog>> getHistory() {
        return ResponseEntity.ok(genieService.getHistory());
    }
}