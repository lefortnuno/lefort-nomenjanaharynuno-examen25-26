package com.lefort.cours_service.repositories;

import com.lefort.cours_service.entities.Cour;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourRepository extends JpaRepository<Cour, Long> {
}
