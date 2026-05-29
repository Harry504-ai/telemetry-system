package com.satellite.telemetry_system.controller;

import com.satellite.telemetry_system.model.Telemetry;
import org.springframework.web.bind.annotation.*;
import com.satellite.telemetry_system.service.TelemetryService;




import java.util.List;

@RestController
@RequestMapping("/api/telemetry")
public class TelemetryController {

	private final TelemetryService telemetryService;
	
	public TelemetryController(TelemetryService telemetryService) {
        this.telemetryService = telemetryService;
    }
 

	@PostMapping
	public Telemetry addTelemetry(@RequestBody Telemetry telemetry) {
	    return telemetryService.addTelemetry(telemetry);
	}

	@GetMapping
	public List<Telemetry> getAllTelemetry() {
	    return telemetryService.getAllTelemetry();
	    
	    
	}
}