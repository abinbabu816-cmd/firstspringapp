
package com.example.firstspringapp.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController {

    @GetMapping
    public String getStudent() {
        return "Student Name: Anu, Age: 22";
    }

    @PostMapping
    public String addStudent() {
        return "Student Added Successfully!";
    }

    @PutMapping
    public String updateStudent() {
        return "Student Updated Successfully!";
    }
    @DeleteMapping
    public String deleteStudent() {
        return "Student Deleted Successfully!";
    }
    @GetMapping("/{id}")
    public String getStudentById(@PathVariable int id) {
        return "Student ID: " + id;
    }
    @GetMapping("/name")
    public String getStudentByName(@RequestParam String name) {
        return "Student Name: " + name;
    }
    @GetMapping("/age/{age}")
    public String getStudentAge(@PathVariable int age) {
        return "Student Age: " + age;
    }
}

