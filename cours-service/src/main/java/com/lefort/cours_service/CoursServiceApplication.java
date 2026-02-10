package com.lefort.cours_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.lefort.cours_service.entities.Cour;
import com.lefort.cours_service.repositories.CourRepository;
import com.lefort.cours_service.web.CourController;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication; 
import org.springframework.context.annotation.Bean;

 
@SpringBootApplication
public class CoursServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(CoursServiceApplication.class, args);
	}

    @Bean
    CommandLineRunner run(CourRepository coursRepository) {
        return args -> {
            Cour c1 = Cour
                    .builder()
                    .idModule(1L)
                    .titre("Android")
                    .professeur("Prof Android") 
                    .prix(5000L) 
                    .nbHeures(5L)  
                    .build();
            coursRepository.save(c1);

        	System.out.println("COUR CREE : " + c1);
            Cour c2 = Cour
                    .builder()
                    .idModule(2L)
                    .titre("Systeme Repartie")
                    .professeur("Prof Systeme Repartie") 
                    .prix(15000L) 
                    .nbHeures(10L)  
                    .build();
            coursRepository.save(c2);

        	System.out.println("COUR CREE : " + c2);
        };
    }

}
