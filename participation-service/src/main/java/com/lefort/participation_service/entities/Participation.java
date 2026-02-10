package com.lefort.participation_service.entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime; 
import com.lefort.participation_service.modele.Student;
import com.lefort.participation_service.modele.Cour;

@Entity
@Getter @Setter @AllArgsConstructor @NoArgsConstructor @ToString 
@Builder 

public class Participation {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idParticipation; 
    private LocalDateTime dateInscription;  
    
    private String studentId; 
    private Long courId;

    @Transient
    private Student etudiant;
 
    @Transient
    private Cour module;
    
    @PrePersist
    protected void onCreate() {
        this.dateInscription = LocalDateTime.now(); 
    } 
}
