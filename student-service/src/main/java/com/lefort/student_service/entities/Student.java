package com.lefort.student_service.entities;
 
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime; 

@Entity
@Getter
@Setter
@ToString
@AllArgsConstructor @NoArgsConstructor @Builder

@Table(name = "students")
public class Student {
    @Id  
    private String idEtudiant;  
    private String nom;
    private String email;
    private LocalDateTime created_at; 
    
    @PrePersist
    protected void onCreate() {
        this.created_at = LocalDateTime.now();
    }
}

