package com.example.droolsapp.controller;

import com.example.droolsapp.model.ValidationRequest;
import com.example.droolsapp.service.DroolsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ValidationController {

    @Autowired
    private DroolsService droolsService;

    @PostMapping("/validar")
    public ResponseEntity<ValidationRequest> validar(@RequestBody ValidationRequest request) {
        ValidationRequest result = droolsService.validate(request);
        return ResponseEntity.ok(result);
    }
}