package com.example.leaf.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.leaf.model.Student;

@Controller
public class StudentController {

    @Value("${countries}")
    private List<String> countries;

    @Value("${progLanguage}")
    private List<String> progLanguage;

    @Value("${OperatingSystem}")
    private List<String> OperatingSystem;

    @GetMapping("/showStudentForm")
    public String showForm(Model model){

        Student student = new Student();
        model.addAttribute("student", student);

        model.addAttribute("countries", countries);

        model.addAttribute("progLanguage", progLanguage);

        model.addAttribute("OperatingSystem", OperatingSystem);

        return "studentForm";
    }

    @PostMapping("/processStudentForm")
    public String processStudentForm(@ModelAttribute("student") Student student){

        return "studentConfirm";
    }

}
