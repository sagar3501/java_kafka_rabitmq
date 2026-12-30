package com.sagar.App.controller;

import com.sagar.App.DTO.StudentDTO;
import com.sagar.App.Repository.StudentRepo;
import com.sagar.App.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class Stud {

    @Autowired
    StudentRepo studentRepo;

    @Autowired
    StudentService studentService;


    @PostMapping("/addstudent")
    public StudentDTO addStudents(@RequestBody StudentDTO stud){
        studentService.addStudent(stud);
        return stud;
    }

    @GetMapping("/getStudent/{studId}")
    public ResponseEntity<?> getStudent(@PathVariable String studId){
        StudentDTO stud = studentService.getStudent(studId);
        if(stud == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No student found with ID " + studId);
        }
        return ResponseEntity.ok(studentService.getStudent(studId));
    }
    @GetMapping
    public List<StudentDTO> Students(){
        return studentService.getStudents();
    }

    @PutMapping("/editstudent/{studId}")
    public ResponseEntity<?> editStudent(@PathVariable String studId,
                                      @RequestBody StudentDTO studentDTO){
        StudentDTO updatedStudent = studentService.updateStudent(studentDTO,studId);
        if(updatedStudent == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No Student Found with ID " + studId);
        }
        return ResponseEntity.ok(updatedStudent);
    }

    @DeleteMapping("/deleteStudent/{studId}")
    public ResponseEntity<?> deleteStudent(@PathVariable String studId){
        return studentService.deleteStudent(studId);
    }
    @GetMapping("/getStudentByLocation/{location}")
    public ResponseEntity<?> getStudentByLocation(@PathVariable String location) {
        List<StudentDTO> students = studentService.getStudentsByLocation(location);
        if(students.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No Student Found in Location " + location);
        }
        return ResponseEntity.ok(students);
    }
}
