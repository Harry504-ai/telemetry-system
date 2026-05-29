package com.satellite.telemetry_system.simulator;

import com.satellite.telemetry_system.model.Telemetry;
import com.satellite.telemetry_system.service.TelemetryService;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Random;

@Component
public class TelemetrySimulator {

    private final TelemetryService telemetryService;
    private final SimpMessagingTemplate messagingTemplate;
    private final Random random = new Random();

    public TelemetrySimulator(
            TelemetryService telemetryService,
            SimpMessagingTemplate messagingTemplate) {

        this.telemetryService = telemetryService;
        this.messagingTemplate = messagingTemplate;
    }

    @Scheduled(fixedRate = 5000)
    public void generateTelemetry() {

        Telemetry telemetry = new Telemetry(
                "SAT-" + (random.nextInt(3) + 1),
                1000 + random.nextDouble() * 500,
                7 + random.nextDouble(),
                20 + random.nextDouble() * 30
        );

        Telemetry savedTelemetry =
                telemetryService.addTelemetry(telemetry);

        messagingTemplate.convertAndSend(
                "/topic/telemetry",
                savedTelemetry
        );

        System.out.println(
                "Generated and Saved: "
                + savedTelemetry.getSatelliteId()
        );
    }
}