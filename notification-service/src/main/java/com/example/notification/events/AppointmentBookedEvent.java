package com.example.notification.events;

public record AppointmentBookedEvent(String appointmentId, String doctorId, String time) {}
