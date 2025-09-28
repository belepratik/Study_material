package com.practice.springBoot.firstApp.CRUDTry.student;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Repository
public class StudentRepository {

    private static List<Student> list = new ArrayList<>();
    private static int usersCount = 0;

    static{
          list.add(new Student(++usersCount,"Pratik","RR","Dewas"));
          list.add(new Student(++usersCount,"Ankit","KP","JJ"));
          list.add(new Student(++usersCount,"Rahul","Kapil","Ujjain"));
    }

    public List<Student> getAllStudent(){
        return list;
    }

    public Student findById(int id){
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId() == (id)) {
                return list.get(i);
            }
        }
        return null;
    }

    public List<Student> search(String name) {
        return list.stream().filter(x -> x.getName().startsWith(name)).collect(Collectors.toList());
    }

    public Student save(Student s){
        Student student = new Student();
        student.setId(s.getId());
        student.setName(s.getName());
        student.setCity(s.getCity());
        student.setFatherName(s.getFatherName());
        list.add(student);
        return student;
    }

    public String delete(Integer id) {
        list.removeIf(x -> x.getId() == (id));
        return null;
    }

    public Student update(Student product) {
        int idx = 0;
        int id = 0;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId() == (product.getId())) {
                id = product.getId();
                idx = i;
                break;
            }
        }

        Student product1 = new Student();
        product1.setId(id);
        product1.setName(product.getName());
        product1.setCity(product.getCity());
        product1.setFatherName(product.getFatherName());
        list.set(idx, product);
        return product1;
    }

}
