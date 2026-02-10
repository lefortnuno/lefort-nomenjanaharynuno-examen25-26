package com.lefort.cours_service.entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime; 

@Entity
@Getter
@Setter
@ToString
@AllArgsConstructor @NoArgsConstructor @Builder

@Table(name = "cours")
public class Cour {
    @Id  
    private Long idModule;
    private String titre;  
    private String professeur;
    private Long prix;
    private Long nbHeures; 
    private LocalDateTime created_at; 
    
    @PrePersist
    protected void onCreate() {
        this.created_at = LocalDateTime.now();
    }
}
 