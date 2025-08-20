package com.example.demo.repository;

import java.util.List;

import com.example.demo.controller.OrganizationController;

public interface OrganizationRepository extends JpaRepository<OrganizationController, Long> {

    List<OrganizationController> findAll();

    Object findById(Long id);

    OrganizationController save(OrganizationController organization);

    void deleteById(Long id);
}
