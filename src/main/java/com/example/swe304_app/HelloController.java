package com.example.swe304_app;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/status")
    public String status() {
        return "SWE304 Proje 4 calisiyor!";
    }
}
