package com.zaewe.cbims.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class healthController {

    @GetMapping("/health")
    public ResponseEntity <String> healthCheck() {
        return ResponseEntity.ok("Server is awake and running");
    }
}
