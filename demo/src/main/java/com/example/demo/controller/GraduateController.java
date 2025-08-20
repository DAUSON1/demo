package com.example.demo.controller;

import com.example.demo.entity.Graduate;
import com.example.demo.service.GraduateService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/graduates")
public class GraduateController {

    private final GraduateService graduateService;

    // Constructor injection
    public GraduateController(GraduateService graduateService) {
        this.graduateService = graduateService;
    }

    // Get all graduates
    @GetMapping
    public List<Graduate> getAllGraduates() {
        return graduateService.getAllGraduates();
    }

    // Get graduate by ID
    @GetMapping("/{id}")
    public Graduate getGraduateById(@PathVariable Long id) {
        return graduateService.getGraduateById(id);
    }

    // Add new graduate
    @PostMapping
    public Graduate addGraduate(@RequestBody Graduate graduate) {
        return graduateService.addGraduate(graduate);
    }

    // Update graduate
    @PutMapping("/{id}")
    public Graduate updateGraduate(@PathVariable Long id, @RequestBody Graduate graduate) {
        return graduateService.updateGraduate(id, graduate);
    }

    // Delete graduate
    @DeleteMapping("/{id}")
    public String deleteGraduate(@PathVariable Long id) {
        graduateService.deleteGraduate(id);
        return "Graduate with ID " + id + " deleted successfully.";
    }
}
