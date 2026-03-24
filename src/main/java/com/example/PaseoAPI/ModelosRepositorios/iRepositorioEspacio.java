package com.example.PaseoAPI.ModelosRepositorios;

import com.example.PaseoAPI.Modelos.Espacio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface iRepositorioEspacio extends JpaRepository<Espacio, UUID> {

}

