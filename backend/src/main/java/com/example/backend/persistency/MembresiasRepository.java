package com.example.backend.persistency;

import com.example.backend.entities.Membresias;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MembresiasRepository extends JpaRepository<Membresias,Long> {

}
