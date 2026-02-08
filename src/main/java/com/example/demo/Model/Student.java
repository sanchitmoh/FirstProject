package com.example.demo.Model;

import org.springframework.stereotype.Component;

@Component
public class Student {

    private  Integer uuid;
    private  String name;
    private  Integer age ;
    private  String gender;

    public Student(Integer uuid,String name, Integer age, String gender) {
        this.uuid=uuid;
        this.name=name;
        this.age=age;
        this.gender = gender;
    }
    public Student(){
        super();
    }


    public Integer getUuid() {
        return uuid;
    }

    public void setUuid(int uuid) {
        this.uuid = uuid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Student{" +
                "uuid=" + uuid +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", gender='" + gender + '\'' +
                '}';
    }

}
