package com.example.demo.controller;

import com.example.demo.entity.Graduate;
import com.example.demo.repository.GraduateRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/graduates")
public class GraduateController {

    private final GraduateRepository graduateRepository;

    public GraduateController(GraduateRepository graduateRepository) {
        this.graduateRepository = graduateRepository;
    }

    @GetMapping
    public List<Graduate> getAllGraduates() {
        return graduateRepository.findAll();
    }

    @PostMapping
    public Graduate createGraduate(@RequestBody Graduate graduate) {
        return graduateRepository.save(graduate);
    }
}
