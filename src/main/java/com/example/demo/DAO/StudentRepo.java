package com.example.demo.DAO;

import com.example.demo.Model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
@Repository
public class StudentRepo implements StudentDAO{
    @Autowired
    private  JdbcTemplate template;

    private final RowMapper<Student> rowMapper= new RowMapper<Student>() {
        @Override
        public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
            Student student=new Student();
            student.setUuid(rs.getInt("uuid"));
            student.setName(rs.getString("name"));
            student.setAge(rs.getInt("age"));
            student.setGender(rs.getString("gender"));
            return  student;
        }
    };



    @Override
    public int save(Student student) {
        String sql="INSERT INTO Students(name, age , gender)Values (?,?,?)";
        return template.update(sql,student.getName(),student.getAge(),student.getGender());
    }

    @Override
    public Student findById(int uuid) {
        String sql ="SELECT * FROM Students WHERE uuid= ?";
        return template.queryForObject(sql,rowMapper,uuid);
    }

    @Override
    public int update(Student student ,int uuid){
        String sql="UPDATE Students set name= ?, age=?, gender=? WHERE uuid=?";
        return template.update(sql,student.getName(),student.getAge(),student.getGender(),uuid);
    }

    @Override
    public List<Student> getAll() {
        String sql="SELECT * FROM Students";

        return template.query(sql,rowMapper);
    }

    @Override
    public int delete(int uuid) {
        String sql="DELETE FROM Students WHERE uuid=?";
        return template.update(sql,uuid);
    }

    //update for curd
    //
}
