package com.example.PaseoAPI.ModelosRepositorios;

import com.example.PaseoAPI.Modelos.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface iRepositorioReserva extends JpaRepository<Reserva, UUID> {


}
