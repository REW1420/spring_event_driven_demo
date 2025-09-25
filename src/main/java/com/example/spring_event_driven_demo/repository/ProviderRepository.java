package com.example.spring_event_driven_demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.spring_event_driven_demo.model.Provider;

public interface ProviderRepository extends JpaRepository<Provider, Long> {
}