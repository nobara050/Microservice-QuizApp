package com.Nobara.QuestionService.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class HomeController {
    @GetMapping({ "/", "/home", "/index" })
    public String getHomeString() {
        return "This is Question Service";
    }
}
