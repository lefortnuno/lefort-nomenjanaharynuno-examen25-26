package com.lefort.participation_service.repositories;

import com.lefort.participation_service.entities.Participation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import java.util.List;

public interface ParticipationRepository  extends JpaRepository<Participation, Long> { 
}
