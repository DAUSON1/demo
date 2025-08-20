package com.example.demo.service;

import com.example.demo.entity.Graduate;
import com.example.demo.repository.GraduateRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GraduateService {

    private final GraduateRepository graduateRepository;

    // Constructor injection
    public GraduateService(GraduateRepository graduateRepository) {
        this.graduateRepository = graduateRepository;
    }

    // Get all graduates
    public List<Graduate> getAllGraduates() {
        return graduateRepository.findAll();
    }

    // Get one graduate by ID
// Get one graduate by ID
public Graduate getGraduateById(Long id) {
    return (Graduate) (graduateRepository.findById(id));
            
}

    

    // Add new graduate
    public Graduate addGraduate(Graduate graduate) {
        if (graduate.getName() == null || graduate.getName().isEmpty()) {
            throw new IllegalArgumentException("Graduate name is required");
        }
        return graduateRepository.save(graduate);
    }

    // Update graduate
    public Graduate updateGraduate(Long id, Graduate graduateDetails) {
        Graduate graduate = getGraduateById(id);
        graduate.setName(graduateDetails.getName());
        graduate.setEmail(graduateDetails.getEmail());
        graduate.setGraduationYear(graduateDetails.getGraduationYear());
        return graduateRepository.save(graduate);
    }

    // Delete graduate
    public void deleteGraduate(Long id) {
        Graduate graduate = getGraduateById(id);
        graduateRepository.delete(graduate);
    }
}
