package com.lefort.participation_service.web;

import com.lefort.participation_service.entities.Participation;
import com.lefort.participation_service.service.ParticipationService; 
import org.springframework.web.bind.annotation.*; 
import java.util.*;

@RestController
@RequestMapping("/participations")
public class ParticipationController {

    private final ParticipationService participationService; 

    public ParticipationController(ParticipationService participationService) {
        this.participationService = participationService; 
    }  

    // ======================== GET ALL ========================
    @GetMapping
    public List<Participation> findAll() {
        return participationService.getAllParticipations();
    }

    // ======================== GET BY ID ========================
    @GetMapping("/{id}")
    public Participation findById(@PathVariable("id") Long id) {
        return participationService.getParticipationById(id);
    }

    // ======================== SAVE ========================
    @PostMapping
    public Participation save(@RequestBody Participation participation) {
        return participationService.createParticipation(participation);
    }

    // ======================== UPDATE ========================
    @PutMapping("/{id}")
    public Participation update(@PathVariable("id") Long id, @RequestBody Participation participation) {
        return participationService.updateParticipation(id, participation);
    }

    // ======================== DELETE ========================
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable("id") Long id) {
        participationService.deleteParticipation(id);
    }
}
