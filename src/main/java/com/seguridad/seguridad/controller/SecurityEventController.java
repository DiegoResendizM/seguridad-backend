package com.seguridad.seguridad.controller;

import com.seguridad.seguridad.model.SecurityEvent;
import com.seguridad.seguridad.repository.SecurityEventRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/events")
public class SecurityEventController {

    private final SecurityEventRepository repository;

    public SecurityEventController(SecurityEventRepository repository) {
        this.repository = repository;
    }

    // Simula que un sensor envía un evento
    @PostMapping
    public SecurityEvent createEvent(@RequestBody SecurityEvent event) {
        return repository.save(event);
    }
}
