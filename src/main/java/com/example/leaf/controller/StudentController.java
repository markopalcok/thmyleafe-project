package com.example.leaf.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.propertyeditors.StringTrimmerEditor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.leaf.model.Student;

import jakarta.validation.Valid;

@Controller
public class StudentController {

    @Value("${countries}")
    private List<String> countries;

    @Value("${progLanguage}")
    private List<String> progLanguage;

    @Value("${OperatingSystem}")
    private List<String> OperatingSystem;

    @GetMapping("/showStudentForm")
    public String showForm(Model model) {

        Student student = new Student();
        model.addAttribute("student", student);

        model.addAttribute("countries", countries);

        model.addAttribute("progLanguage", progLanguage);

        model.addAttribute("OperatingSystem", OperatingSystem);

        return "studentForm";
    }

    @PostMapping("/processStudentForm")
    public String processStudentForm(@Valid @ModelAttribute("student") Student student, BindingResult bindingResult, Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("countries", countries);

            model.addAttribute("progLanguage", progLanguage);

            model.addAttribute("OperatingSystem", OperatingSystem);

            return "studentForm";

        } else {
            return "studentConfirm";
        }

    }

    @InitBinder
    public void initBinder(WebDataBinder dataBinder) {

        StringTrimmerEditor stringTrimmerEditor = new StringTrimmerEditor(true);
        dataBinder.registerCustomEditor(String.class, stringTrimmerEditor);

    }

}
