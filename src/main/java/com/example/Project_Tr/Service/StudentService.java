package com.example.Project_Tr.Service;

import com.example.Project_Tr.Entity.student;
import com.example.Project_Tr.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    StudentRepository repo;
    public List<student> getAllStudents(){
        return repo.findAll();
    }

    public student saveStudent(student Student){
        return repo.save(Student);
    }

    public student updateStudent(student Student){
        return repo.save(Student);
    }

    public void deleteStudent(int id){
        repo.deleteById(id);
    }

}
