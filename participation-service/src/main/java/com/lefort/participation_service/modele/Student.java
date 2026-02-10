package com.lefort.participation_service.modele;
 
import lombok.*; 
import jakarta.persistence.*; 

// @Table(name = "users")
@Setter @Getter @ToString @NoArgsConstructor @AllArgsConstructor
@Builder
public class Student {
    private String idEtudiant;
    private String nom; 
    private String email; 
}
