package com.example.PaseoAPI.Servicios;

import com.example.PaseoAPI.Modelos.Reserva;
import com.example.PaseoAPI.ModelosRepositorios.iRepositorioEspacio;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.UUID;

public class ReservaServicio {

    @Autowired
    private iRepositorioEspacio repositorioServicio;

    public boolean guardarReservaEnBD(Reserva datos){return false;};

    public boolean modificarReservaEnBD(Reserva datos, UUID id){return false;};

    public boolean eliminarReservaEnBD(UUID id){return false;};

    public boolean buscarReservaEnBD(){return false;};
}


