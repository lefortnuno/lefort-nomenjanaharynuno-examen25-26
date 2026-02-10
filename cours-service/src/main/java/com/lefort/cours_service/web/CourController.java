package com.lefort.cours_service.web;

import com.lefort.cours_service.entities.Cour; 
import com.lefort.cours_service.repositories.CourRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*; 

import org.springframework.beans.factory.annotation.Autowired;
import java.util.*;

@RestController
public class CourController {
    CourRepository courRepository;
    @Autowired 

    public  CourController(CourRepository courRepository) {
        this.courRepository = courRepository;
    }

    @GetMapping("/cours")
    public List<Cour> getAllCours() {
        return courRepository.findAll();
    }

    @GetMapping("/cours/{id}")
    public Cour getCourById(@PathVariable("id") Long id) {
        return courRepository.findById(id).orElseThrow();
    }

    @PostMapping("/cours")
    public Cour createCour(@RequestBody Cour cour) {
        return courRepository.save(cour);
    }

    @PutMapping("/cours/{id}")
    public Cour updateCour(@PathVariable("id") Long id, @RequestBody Cour cour) {
        Cour p = courRepository.findById(id).get();
        BeanUtils.copyProperties(cour, p);
        courRepository.save(p);
        return p;
    }

    @DeleteMapping("/cours/{id}")
    public void deleteCour(@PathVariable("id") Long id) {
        courRepository.deleteById(id);
    }
 
     
}
