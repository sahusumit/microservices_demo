package com.example.notification.kafka;

import com.example.notification.events.AppointmentBookedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationListener {

    @KafkaListener(topics = "appointment-booked", groupId = "notification-service", containerFactory = "kafkaListenerContainerFactory")
    public void onAppointmentBooked(AppointmentBookedEvent event) {
        System.out.println("📩 Sending notification for appointment: " + event);
    }
}
