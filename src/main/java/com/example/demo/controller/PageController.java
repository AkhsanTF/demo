package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String home() {
        return "index";  // akan menampilkan templates/index.html
    }

    @GetMapping("/about")
    public String about() {
        return "about";  // akan menampilkan templates/about.html
    }
}   