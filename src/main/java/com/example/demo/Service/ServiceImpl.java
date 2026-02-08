package com.example.demo.Service;

import com.example.demo.Model.Student;

import java.util.List;

public interface ServiceImpl {

    void save(Student student);
    List<Student>getAll ();
    void update(Student student, int uuid);
    Student getById(int uuid);
    void delete(int uuid);


}
