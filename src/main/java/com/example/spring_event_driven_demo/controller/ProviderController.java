package com.example.spring_event_driven_demo.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.spring_event_driven_demo.dto.ProviderDto;
import com.example.spring_event_driven_demo.model.Provider;
import com.example.spring_event_driven_demo.service.ProviderService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/providers")
public class ProviderController {
    private final ProviderService service;

    public ProviderController(ProviderService service) {
        this.service = service;
    }

    @GetMapping
    public List<Provider> list() {
        return service.listAll();
    }

    @GetMapping("/{id}")
    public Provider get(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public ResponseEntity<Provider> create(@Valid @RequestBody ProviderDto dto) {
        Provider p = service.create(dto);
        return ResponseEntity.created(URI.create("/api/providers/" + p.getId())).body(p);
    }

    @PutMapping("/{id}")
    public Provider update(@PathVariable Long id, @Valid @RequestBody ProviderDto dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
