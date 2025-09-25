package com.example.spring_event_driven_demo.events;

import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class ProviderEventListener {

    @Async
    @EventListener
    public void onProviderCreated(ProviderCreatedEvent event) {
        // Simular tarea en background
        try {
            Thread.sleep(2000); // simulación
            System.out.println("Listener: provider created: " + event.getProviderId() + " name=" + event.getName());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}