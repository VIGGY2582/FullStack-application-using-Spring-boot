package com.example.studentFormApi;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentFormController {

    private List<StudentModel> students = new ArrayList<>();


    @PostMapping
    public StudentModel add(@RequestParam String name,@RequestParam String dept){
        StudentModel student = new StudentModel(name,dept);
        students.add(student);
        return student;
    }

    @GetMapping
    public List<StudentModel> getDetails(){
        return students;
    }

}
