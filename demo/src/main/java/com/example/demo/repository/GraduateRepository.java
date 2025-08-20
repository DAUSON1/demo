package com.example.demo.repository;

import com.example.demo.entity.Graduate;

import java.util.List;

import org.springframework.stereotype.Repository;

@Repository  // optional, Spring Data JPA inahandle automatically
public interface GraduateRepository extends JpaRepository<Graduate, Long> {

    Graduate save(Graduate graduate);
    // hakuna code nyingine hapa, JpaRepository inatoa CRUD zote

    void delete(Graduate graduate);

    List<Graduate> findAll();

    Graduate findById(Long id);
}
