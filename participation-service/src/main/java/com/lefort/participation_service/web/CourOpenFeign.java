package com.lefort.participation_service.web;

import com.lefort.participation_service.modele.Cour;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient("COURS-SERVICE")
public interface CourOpenFeign {
    @GetMapping("/cours")
    public List<Cour> getAllCours();

    @GetMapping("/cours/{id}")
    public Cour getCourById(@PathVariable("id") Long id); 
}
