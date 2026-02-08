package com.example.demo.DTO;



import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class StudentRequestDTO {
    private  Integer uuid;

    @NotBlank(message = "name is required")
    private  String name;

    @NotNull(message = "age is required")
    @Min(value = 0, message = "age must be >= 0")
    private  Integer age ;

    @NotBlank(message = "gender is required")
    private  String gender;


    public Integer getUuid() { return uuid; }
    public void setUuid(Integer uuid) { this.uuid = uuid; }
    public static String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public static Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
    public static String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender;}


}
