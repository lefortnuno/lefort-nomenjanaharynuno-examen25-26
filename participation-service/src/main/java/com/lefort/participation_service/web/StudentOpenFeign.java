package com.lefort.participation_service.web;

import com.lefort.participation_service.modele.Student;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient("SRUDENT-SERVICE")
public interface StudentOpenFeign {
    @GetMapping("/students")
    public List<Student> getAllStudents();
    @GetMapping("/students/{id}")
    public Student getStudentById(@PathVariable("id") String id);
}
