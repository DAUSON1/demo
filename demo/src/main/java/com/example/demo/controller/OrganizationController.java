package com.example.demo.controller;

import com.example.demo.service.OrganizationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/organizations")
public class OrganizationController {

    private final OrganizationService organizationService;

    public OrganizationController(OrganizationService organizationService) {
        this.organizationService = organizationService;
    }

    @GetMapping
    public List<Organization> getAllOrganizations() {
        return organizationService.getAllorganizations();
    }

    @GetMapping("/{id}")
    public Organization getOrganizationById(@PathVariable Long id) {
        return organizationService.getorganizationById(id);
    }

    @PostMapping
    public Organization addOrganization(@RequestBody Organization organization) {
        return organizationService.addorganization(organization);
    }

    @PutMapping("/{id}")
    public Organization updateOrganization(@PathVariable Long id, @RequestBody Organization organization) {
        return organizationService.updatoOrganization(id, organization);
    }

    @DeleteMapping("/{id}")
    public String deleteOrganization(@PathVariable Long id) {
        organizationService.deleteOrganization(id);
        return "Organization with ID " + id + " deleted successfully.";
    }

    public Object getName() {
       
        throw new UnsupportedOperationException("Unimplemented method 'getName'");
    }

    public Object getDescription() {
       
        throw new UnsupportedOperationException("Unimplemented method 'getDescription'");
    }

    public Object getLogoUrl() {
       
        throw new UnsupportedOperationException("Unimplemented method 'getLogoUrl'");
    }

    public void setLogoUrl(Object logoUrl) {
        
        throw new UnsupportedOperationException("Unimplemented method 'setLogoUrl'");
    }

    public void setDescription(Object description) {
       
        throw new UnsupportedOperationException("Unimplemented method 'setDescription'");
    }

    public void setName(Object name) {
      
        throw new UnsupportedOperationException("Unimplemented method 'setName'");
    }
}
