package com.lefort.student_service;

import com.lefort.student_service.entities.Student;
import com.lefort.student_service.repositories.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;  

@SpringBootApplication
public class StudentServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(StudentServiceApplication.class, args);
	}

    @Bean
    CommandLineRunner init(StudentRepository studentRepository) {
        return args -> {
            Student l1= Student.builder()
                    .idEtudiant("1")
                    .nom("admin")   
                    .email("admin@gmail.com")   
                    .build();
            studentRepository.save(l1);
        	System.out.println("ETUDIANT CREE : " + l1);

            Student l2=Student.builder()
                    .idEtudiant("2")
                    .nom("root") 
                    .email("root@gmail.com")     
                    .build();
            studentRepository.save(l2);
        	System.out.println("ETUDIANT CREE : " + l2);

        };
    }
}
