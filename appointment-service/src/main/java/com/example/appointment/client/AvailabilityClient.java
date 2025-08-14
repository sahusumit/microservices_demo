package com.example.appointment.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "availability-service", url = "http://availability-service:8082")
public interface AvailabilityClient {

    @GetMapping("/api/availability/doctor/{doctorId}/slot/{time}")
    AvailabilityResponse checkAvailability(@PathVariable("doctorId") String doctorId,
                                           @PathVariable("time") String time);

    record AvailabilityResponse(boolean available) {}
}
