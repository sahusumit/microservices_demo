package com.example.appointment.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaProducerConfig {

    // Ensure topic exists
    @Bean
    public NewTopic appointmentBookedTopic() {
        return new NewTopic("appointment-booked", 1, (short) 1);
    }
}
