package com.example.Project_Tr.Repository;

import com.example.Project_Tr.Entity.student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<student,Integer> {
}
