package com.example.springbootFirst.controller;
import com.example.springbootFirst.entity.student;
import com.example.springbootFirst.service.studentService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/students")
public class studentController {

    private studentService studentService;

    public studentController(studentService studentService){
        this.studentService = studentService;
    }




    @PostMapping("/create")
    public String createstudent(@RequestBody student student){

     student student1 =  studentService.createstudent(student);


     return "created successfully.";

    }

}
