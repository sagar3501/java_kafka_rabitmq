package com.sagar.App.Mapper;

import com.sagar.App.DTO.StudentDTO;
import com.sagar.App.Entity.Student;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper {

    public Student toEntity(StudentDTO studentDTO){
        return Student.builder()
                .StudName(studentDTO.getStudentName())
                .Age(studentDTO.getAge())
                .Gender(studentDTO.getGender())
                .Address(studentDTO.getAddress())
                .build();
    }

    public StudentDTO toDto(Student student){
        return StudentDTO.builder()
                .StudentName(student.getStudName())
                .Age(student.getAge())
                .Gender(student.getGender())
                .Address(student.getAddress())
                .build();
    }
}
