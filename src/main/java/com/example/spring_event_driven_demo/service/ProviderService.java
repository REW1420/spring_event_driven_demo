package com.example.spring_event_driven_demo.service;

import com.example.spring_event_driven_demo.dto.ProviderDto;
import com.example.spring_event_driven_demo.events.ProviderCreatedEvent;
import com.example.spring_event_driven_demo.exception.ResourceNotFoundException;
import com.example.spring_event_driven_demo.model.Provider;
import com.example.spring_event_driven_demo.repository.ProviderRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProviderService {
    private final ProviderRepository repo;
    private final ApplicationEventPublisher publisher;

    public ProviderService(ProviderRepository repo, ApplicationEventPublisher publisher) {
        this.repo = repo;
        this.publisher = publisher;
    }

    public List<Provider> listAll() {
        return repo.findAll();
    }

    public Provider findById(Long id) {
        return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Provider not found"));
    }

    @Transactional
    public Provider create(ProviderDto dto) {
        Provider p = new Provider();
        p.setName(dto.name());
        p.setEmail(dto.email());
        Provider saved = repo.save(p);

        // publicar evento: creación de provider
        publisher.publishEvent(new ProviderCreatedEvent(this, saved.getId(), saved.getName(), saved.getEmail()));
        return saved;
    }

    @Transactional
    public Provider update(Long id, ProviderDto dto) {
        Provider p = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Provider not found"));
        p.setName(dto.name());
        p.setEmail(dto.email());
        Provider updated = repo.save(p);
        publisher.publishEvent(new ProviderCreatedEvent(this, updated.getId(), updated.getName(), updated.getEmail())); // o
                                                                                                                        // un
                                                                                                                        // evento
                                                                                                                        // distinto
        return updated;
    }

    public void delete(Long id) {
        if (!repo.existsById(id))
            throw new ResourceNotFoundException("Provider not found");
        repo.deleteById(id);
        // publicar evento de borrado si se quiere
    }
}