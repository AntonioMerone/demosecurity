package com.example.demosecurity.repositories;

import com.example.demosecurity.entities.Viaggio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ViaggiRepository extends JpaRepository<Viaggio, Long> {
}
