package com.example.spring_event_driven_demo.events;

import org.springframework.context.ApplicationEvent;

public class ProviderCreatedEvent extends ApplicationEvent {
    private final Long providerId;
    private final String name;
    private final String email;

    public ProviderCreatedEvent(Object source, Long providerId, String name, String email) {
        super(source);
        this.providerId = providerId;
        this.name = name;
        this.email = email;
    }

    public Long getProviderId() {
        return providerId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}
