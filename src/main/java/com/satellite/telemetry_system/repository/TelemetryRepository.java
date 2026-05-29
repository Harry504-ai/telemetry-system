package com.satellite.telemetry_system.repository;

import com.satellite.telemetry_system.model.Telemetry;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TelemetryRepository extends JpaRepository<Telemetry, Long> {

}
