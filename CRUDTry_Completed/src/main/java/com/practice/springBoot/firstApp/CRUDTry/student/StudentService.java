package com.practice.springBoot.firstApp.CRUDTry.student;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;

    public Student saveStudent(Student student){
        return studentRepository.save(student);
    }

    public List<Student> getStudents(){
        return studentRepository.getAllStudent();
    }

    public Student getStudentById(int Id){
        return studentRepository.findById(Id);
    }

    public String deleteStudent(int id){
        studentRepository.delete(id);
        return "Student removed !! "+ id;
    }

    public Student updateStudent(Student s){
        return studentRepository.update(s);
    }

}
