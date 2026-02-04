package com.streaming.netflix.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MovieController {

    @GetMapping("/movies")
    public String movies() {
        return "Netflix Clone Backend is running 🎬";
    }

    @GetMapping("/health")
    public String health() {
        return "OK";
    }
}