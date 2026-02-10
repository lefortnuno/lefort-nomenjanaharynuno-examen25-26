package com.lefort.participation_service;


import com.lefort.participation_service.entities.Participation;
import com.lefort.participation_service.repositories.ParticipationRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean; 

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class ParticipationServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ParticipationServiceApplication.class, args);
	}
    @Bean
    CommandLineRunner run(ParticipationRepository participationRepository) {
        return args -> {
            Participation participation11 = Participation
                    .builder()
                    .studentId("1") 
                    .courId(1L)  
                    .build();
            participationRepository.save(participation11);
            
        	System.out.println("participation11 CREE : " + participation11);
            Participation participation12 = Participation
                    .builder() 
                    .studentId("1") 
                    .courId(1L)  
                    .build();
            participationRepository.save(participation12); 
            
        	System.out.println("participation11 CREE : " + participation12);
 
        };
    }

}
