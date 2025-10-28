package com.example.leaf.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HelloWorldController {

    @GetMapping("/showForm")
    public String showForm() {
        return "helloworld_form";
    }

    @RequestMapping("/processForm")
    public String processForm() {
        return "processForm";
    }

    @RequestMapping("/processFormVersionTwo")
    public String letsShout(@RequestParam("studentName") String name, Model model) {

        name = name.toUpperCase();

        String result = "Yo " + name;
        model.addAttribute("message", result);

        return "processForm";

    }

}
