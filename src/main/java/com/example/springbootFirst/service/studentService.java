package com.example.springbootFirst.service;
import com.example.springbootFirst.repository.studentRepository;

import org.springframework.stereotype.Component;
import com.example.springbootFirst.entity.student;
import org.springframework.stereotype.Service;


@Service
public class studentService {

    // ye student service student repository ko data dega db me store krne ke liye.

    private studentRepository studentRepository;

    public studentService(studentRepository studentRepository1){
        this.studentRepository = studentRepository1;
    }


    public student createstudent(student student){

        // business logic
        // validation

         student student1 = studentRepository.savedata(student);

         return student1;


    }


}
