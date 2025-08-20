package com.example.demo.service;

import com.example.demo.controller.OrganizationController;
import com.example.demo.repository.OrganizationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrganizationService {

    private final OrganizationRepository organizationRepository;

    public OrganizationService(OrganizationRepository organizationRepository) {
        this.organizationRepository = organizationRepository;
    }

    public List<OrganizationController> getAllOrganizations() {
        return organizationRepository.findAll();
    }

    public OrganizationController getOrganizationById(Long id) {
        return ((OrganizationRepository) organizationRepository.findById(id)).save(null);
    }

    public OrganizationController addOrganization(OrganizationController organization) {
        return organizationRepository.save(organization);
    }

    public OrganizationController updateOrganization(Long id, OrganizationController organization) {
        OrganizationController existing = ((OrganizationRepository) organizationRepository.findById(id)).save(null);
        if (existing != null) {
            existing.setName(organization.getName());
            existing.setDescription(organization.getDescription());
            existing.setLogoUrl(organization.getLogoUrl());
            return organizationRepository.save(existing);
        }
        return null;
    }

    public void deleteOrganization(Long id) {
        organizationRepository.deleteById(id);
    }

    public com.example.demo.controller.Organization updatoOrganization(Long id,
            com.example.demo.controller.Organization organization) {
        
        throw new UnsupportedOperationException("Unimplemented method 'updatoOrganization'");
    }

    public com.example.demo.controller.Organization addorganization(
            com.example.demo.controller.Organization organization) {
       
        throw new UnsupportedOperationException("Unimplemented method 'addorganization'");
    }

    public com.example.demo.controller.Organization getorganizationById(Long id) {
       
        throw new UnsupportedOperationException("Unimplemented method 'getorganizationById'");
    }

    public List<com.example.demo.controller.Organization> getAllorganizations() {
      
        throw new UnsupportedOperationException("Unimplemented method 'getAllorganizations'");
    }
}
