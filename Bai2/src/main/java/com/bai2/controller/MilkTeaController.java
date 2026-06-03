package com.bai1.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class MilkTeaController {
    @GetMapping("/menu")
    public String menu() {
        return """ 
        Trà sữa truyền thống Trà đào Matcha Latte""";
    }
}