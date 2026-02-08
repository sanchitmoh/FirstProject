package com.example.demo.DAO;

import com.example.demo.Model.Student;

import java.util.List;

public interface StudentDAO {

   int save(Student student);
   Student findById(int uuid);
   int update(Student student,int uuid);
   List<Student>getAll();
   int delete(int uuid);
}
