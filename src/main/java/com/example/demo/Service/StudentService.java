package com.example.demo.Service;

import com.example.demo.DAO.StudentRepo;
import com.example.demo.Model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class StudentService implements ServiceImpl{
    @Autowired
    private StudentRepo repo;
    @Override
    public void save(Student student) {
        repo.save(student);

    }

    @Override
    public List<Student> getAll() {
        return  repo.getAll();
    }

    @Override
    public void update(Student student, int uuid) {
        repo.update(student,uuid);

    }

    @Override
    public Student getById(int uuid) {
        return repo.findById(uuid);
    }

    @Override
    public void delete(int uuid) {
        repo.delete(uuid);
    }
}
