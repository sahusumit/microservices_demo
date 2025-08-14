package com.example.appointment.events;

public record AppointmentBookedEvent(String appointmentId, String doctorId, String time) {}
