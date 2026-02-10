package com.lefort.student_service.service;

import com.lefort.student_service.entities.StudentCreatedEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class StudentEventProducer {

    private final KafkaTemplate<String, StudentCreatedEvent> kafkaTemplate;

    public StudentEventProducer(KafkaTemplate<String, StudentCreatedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishStudentCreated(StudentCreatedEvent event) {
        kafkaTemplate.send("student.created", event.getStudentId(), event);
    }
}
