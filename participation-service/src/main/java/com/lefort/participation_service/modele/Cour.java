package com.lefort.participation_service.modele;

import lombok.*; 

@Setter
@Getter
@ToString
@NoArgsConstructor
@AllArgsConstructor

public class Cour {
    private Long idModule;
    private String titre;  
    private String professeur;  
    private Long prix;  
    private Long nbHeure;  

}
 