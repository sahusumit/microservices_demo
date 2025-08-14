package com.example.availability.web;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/availability")
public class AvailabilityController {

    // Simple demo: doctor not available at 10:30, available otherwise
    @GetMapping("/doctor/{doctorId}/slot/{time}")
    public com.example.availability.web.AvailabilityResponse checkAvailability(@PathVariable String doctorId, @PathVariable String time) {
        boolean available = !"10:30".equals(time);
        return new com.example.availability.web.AvailabilityResponse(available);
    }

//    public record AvailabilityResponse(boolean available) {
//
//    }
}
