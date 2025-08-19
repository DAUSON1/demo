package com.example.demo.repository;

import com.example.demo.entity.Graduate;

import java.util.List;

import org.springframework.stereotype.Repository;

@Repository
public interface GraduateRepository extends JpaRepository<Graduate, Long> {

    Graduate save(Graduate graduate);

    List<Graduate> findAll();
}
