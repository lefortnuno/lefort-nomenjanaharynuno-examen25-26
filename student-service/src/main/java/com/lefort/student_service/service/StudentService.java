package com.lefort.student_service.service;

import com.lefort.student_service.entities.Student;
import com.lefort.student_service.repositories.StudentRepository;
import com.lefort.student_service.entities.StudentCreatedEvent;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final StudentEventProducer studentEventProducer;

    public StudentService(StudentRepository studentRepository,
                       StudentEventProducer studentEventProducer) {
        this.studentRepository = studentRepository;
        this.studentEventProducer = studentEventProducer;
    }
    
    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    public Student findById(String id) {
        return studentRepository.findById(id).orElseThrow();
    }

    public Student createStudent(Student student) {
        // Sauvegarde DB
        Student savedStudent = studentRepository.save(student);

        // Publication Kafka
        studentEventProducer.publishStudentCreated(
            new StudentCreatedEvent(
                savedStudent.getIdEtudiant(),
                savedStudent.getNom(),
                savedStudent.getEmail()
            )
        );

        return savedStudent;
    }

    public Student ensureStudent(Student student) {
        return studentRepository
            .findById(student.getIdEtudiant())
            .orElseGet(() -> studentRepository.save(student));
    }
}
