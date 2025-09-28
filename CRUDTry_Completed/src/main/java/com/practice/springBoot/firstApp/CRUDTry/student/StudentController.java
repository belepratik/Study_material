package com.practice.springBoot.firstApp.CRUDTry.student;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
public class StudentController {
    @Autowired
    private StudentService studentService;


    @GetMapping("/student")
    public List<Student> getAllStudent(){
        return studentService.getStudents();
    }

    @PostMapping("/student/add")
    public Student addStudent(@RequestBody Student student){
        return studentService.saveStudent(student);
    }

    @GetMapping("/student/{id}")
    public Student findStudentById(@PathVariable int id){
        return studentService.getStudentById(id);
    }

    @PutMapping("/student")
    public Student updateProduct(@RequestBody Student student) {
        return studentService.updateStudent(student);
    }

    @DeleteMapping("/student/del/{id}")
    public String deleteProduct(@PathVariable int id) {
        return studentService.deleteStudent(id);
    }
}
