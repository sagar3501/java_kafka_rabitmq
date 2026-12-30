package com.sagar.App.Service;


import com.sagar.App.DTO.StudentDTO;
import com.sagar.App.Entity.Student;
import com.sagar.App.Repository.StudentRepo;
import com.sagar.App.Mapper.StudentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    StudentRepo studentRepo;

    @Autowired
    StudentMapper studentMapper;

    public void addStudent(StudentDTO student){
        studentRepo.save(studentMapper.toEntity(student));
    }

    public StudentDTO updateStudent(StudentDTO studentDTO, String studId) {
        Optional<Student> student = studentRepo.findById(studId);
        if(student.isPresent()){
            Student stud = student.get();
            stud.setStudName(studentDTO.getStudentName());
            stud.setAge(studentDTO.getAge());
            stud.setGender(studentDTO.getGender());
            stud.setAddress(studentDTO.getAddress());
            studentRepo.save(stud);
            return studentMapper.toDto(stud);
        }
        return null;
    }

    public ResponseEntity<?> deleteStudent(String studId) {
        Optional<Student> student = studentRepo.findById(studId);
        if(student.isPresent()){
            Student stud = student.get();
            studentRepo.delete(stud);
            return ResponseEntity.status(HttpStatus.OK).body(studentMapper.toDto(stud));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No Student Found with ID " + studId);
    }

    public List<StudentDTO> getStudents() {
        List<Student> students = studentRepo.findAll();
        List<StudentDTO> studentDTOS = new ArrayList<>();
        for (Student stud : students){
            studentDTOS.add(studentMapper.toDto(stud));
        }
        return studentDTOS;
    }

    public List<StudentDTO> getStudentsByLocation(String Location){
        List<Student> students = studentRepo.findAll();
        List<StudentDTO> studentDTOS = new ArrayList<>();
        students = students.stream().
                filter(stud ->stud.getAddress().equalsIgnoreCase(Location))
                .toList();
        students.forEach(student -> studentDTOS.add(studentMapper.toDto(student)));
        return studentDTOS;
    }

    public StudentDTO getStudent(String studId) {
        Optional<Student> student = studentRepo.findById(studId);
        if(student.isPresent()){
            Student stud = student.get();
            return studentMapper.toDto(stud);
        }
        return null;
    }
}