package com.lefort.participation_service.service;

import com.lefort.participation_service.entities.Participation;
import com.lefort.participation_service.repositories.ParticipationRepository;
import com.lefort.participation_service.modele.Student;
import com.lefort.participation_service.modele.Cour;
import com.lefort.participation_service.web.StudentOpenFeign;
import com.lefort.participation_service.web.CourOpenFeign; 
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ParticipationService {

    private final ParticipationRepository participationRepository; 
    private final StudentOpenFeign userOpenFeign;
    private final CourOpenFeign aiOpenFeign;

    public ParticipationService(ParticipationRepository participationRepository, 
                       StudentOpenFeign userOpenFeign,
                       CourOpenFeign aiOpenFeign) {
        this.participationRepository = participationRepository; 
        this.userOpenFeign = userOpenFeign;
        this.aiOpenFeign = aiOpenFeign;
    }

    // 🔹 GET ALL
    public List<Participation> getAllParticipations() {
        List<Participation> participations = participationRepository.findAll();
        return enrichParticipations(participations);
    }

    // 🔹 GET BY ID
    public Participation getParticipationById(Long id) {
        Participation participation = participationRepository.findById(id).orElseThrow();
        return enrichParticipation(participation);
    }

    // 🔹 CREATE + Kafka event
    public Participation createParticipation(Participation participation) {

        Participation savedParticipation = participationRepository.save(participation);


        return enrichParticipation(savedParticipation);
    }

    // 🔹 UPDATE
    public Participation updateParticipation(Long id, Participation participation) {
        Participation existing = participationRepository.findById(id).orElseThrow();
  
        existing.setIdEtudiant(participation.getStudentId());
        existing.setCourId(participation.getCourId());

        participationRepository.save(existing);

        return enrichParticipation(existing);
    }

    // 🔹 DELETE
    public void deleteParticipation(Long id) {
        participationRepository.deleteById(id);
    }

    private Participation enrichParticipation(Participation participation) {
        // if (participation.getIdEtudiant() != null) {
        //     Student sender = userOpenFeign.getStudentById(participation.getIdEtudiant());
        //     participation.setSender(sender);
        // }

        // if (participation.getCourId() != null) {
        //     Cour ai = aiOpenFeign.getCourById(participation.getCourId());
        //     participation.setCour(ai);
        // }

        return participation;
    }

    private List<Participation> enrichParticipations(List<Participation> participations) {
        List<Student> users = userOpenFeign.getAllStudents();
        List<Cour> ais = aiOpenFeign.getAllCours();

        // for (Participation participation : participations) {

        //     for (Student user : users) {
        //         if (participation.getStudentId() != null &&
        //                 participation.getStudentId().equals(user.getIdEtudiant())) {
        //             participation.setSender(user);
        //         }
 
        //     }

        //     for (Cour ai : ais) {
        //         if (participation.getCourId() != null &&
        //                 participation.getCourId().equals(ai.getIdModule())) {
        //             participation.setCour(ai);
        //         }
        //     }
        // }

        return participations;
    }
}
