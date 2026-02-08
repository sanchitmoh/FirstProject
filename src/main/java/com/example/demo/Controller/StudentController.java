package com.example.demo.Controller;

import com.example.demo.DTO.StudentRequestDTO;
import com.example.demo.Exception.OperationFailedException;
import com.example.demo.Exception.ResourceNotFoundException;
import com.example.demo.Model.Student;
import com.example.demo.Service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/students")
@RestController
public class StudentController {
    @Autowired
    private StudentService service;

@PostMapping

public ResponseEntity<String> save(@Valid @RequestBody StudentRequestDTO studentRequest) {
    try {
        Student student = new Student();
        student.setName(StudentRequestDTO.getName());
        student.setAge(StudentRequestDTO.getAge());
        student.setGender(StudentRequestDTO.getGender());
        service.save(student);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Student created successfully");
    } catch (Exception e) {
        throw new OperationFailedException("save", e.getMessage());
    }
}
@GetMapping
  public  ResponseEntity<List<Student>> getAll(){
      List<Student>list=service.getAll();
      return ResponseEntity.ok(list);

  }

  @PutMapping("/{uuid}")
  public ResponseEntity<String> update(@Valid @PathVariable int uuid, @RequestBody Student student){
    try{
        service.update(student,uuid);
        return ResponseEntity.ok("Student is updated");
    } catch (Exception e) {
        throw new OperationFailedException("update", e.getMessage());
    }
  }
@GetMapping("/{uuid}")
  public ResponseEntity<Student> getByUuid(@PathVariable int uuid){
    Student student=service.getById(uuid);
    if(student==null){
        throw new ResourceNotFoundException("Student not found"+uuid);
    }
    return ResponseEntity.ok(student);
  }


    @DeleteMapping("/{uuid}")
    public ResponseEntity<String> delete(@PathVariable int uuid) {
        try {
            service.delete(uuid);
            return ResponseEntity.ok("Student deleted successfully");
        } catch (Exception e) {
            throw new OperationFailedException("delete", e.getMessage());
        }
    }



}
