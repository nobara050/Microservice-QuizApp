package com.Nobara.QuizService.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class HomeController {
    @GetMapping("/")
    public String getHomeString() {
        return new String("This is Quiz Service");
    }
}
