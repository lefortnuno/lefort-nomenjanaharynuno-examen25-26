package com.lefort.student_service.repositories;

import com.lefort.student_service.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface StudentRepository  extends JpaRepository<Student, String> {
}
