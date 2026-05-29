package com.satellite.telemetry_system.service;

import com.satellite.telemetry_system.model.Telemetry;
import com.satellite.telemetry_system.repository.TelemetryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TelemetryService {

    private final TelemetryRepository repository;

    public TelemetryService(TelemetryRepository repository) {
        this.repository = repository;
    }

    public Telemetry addTelemetry(Telemetry telemetry) {
        return repository.save(telemetry);
    }

    public List<Telemetry> getAllTelemetry() {
        return repository.findAll();
    }
}