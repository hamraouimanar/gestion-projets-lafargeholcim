package com.example.gestionusine.repository;

import com.example.gestionusine.entity.Resource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ResourceRepository 
    extends JpaRepository<Resource, Long> {
}