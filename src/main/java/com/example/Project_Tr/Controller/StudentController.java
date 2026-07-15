package com.example.Project_Tr.Controller;

import com.example.Project_Tr.Entity.student;
import com.example.Project_Tr.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/students")
public class StudentController {
    @Autowired
    StudentService service;
    private student student;

    @GetMapping
    public List<student> getStudent(){
        return service.getAllStudents();
    }

    @PostMapping
    public student addStudent(@RequestBody student student) {
        return service.saveStudent(student);
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable int id){
    service.deleteStudent(id);
    }
    @PutMapping("/{id}")
    public student updateStudent(@PathVariable int id,
                                 @RequestBody student student) {

        student.setId(id);
        return service.updateStudent(student);
    }
}
