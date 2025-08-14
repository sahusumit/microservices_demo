package com.example.appointment.web;

import com.example.appointment.client.AvailabilityClient;
import com.example.appointment.events.AppointmentBookedEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {

    private final AvailabilityClient availabilityClient;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    public AppointmentController(AvailabilityClient availabilityClient, KafkaTemplate<String, Object> kafkaTemplate) {
        this.availabilityClient = availabilityClient;
        this.kafkaTemplate = kafkaTemplate;
    }

    @PostMapping
    public String bookAppointment(@RequestParam String doctorId, @RequestParam String time) {
        var availability = availabilityClient.checkAvailability(doctorId, time);
        if (!availability.available()) {
            return "Doctor not available!";
        }
        String appointmentId = UUID.randomUUID().toString();
        kafkaTemplate.send("appointment-booked", new AppointmentBookedEvent(appointmentId, doctorId, time));
        return "Appointment confirmed: " + appointmentId;
    }
}
