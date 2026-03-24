package com.example.PaseoAPI.Servicios;

import com.example.PaseoAPI.Modelos.Espacio;
import com.example.PaseoAPI.ModelosRepositorios.iRepositorioEspacio;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.UUID;

public class EspacioServicio {

    @Autowired
    private iRepositorioEspacio repositorioEspacio;

    public boolean guardarEspacioEnBD(Espacio datos){return false;};

    public boolean modificarEspacioENBD(Espacio datos, UUID id){return false;};

    public boolean eliminarEspacioEnBD(UUID id){return false;};

    public boolean buscarEspacioEnBD(){return false;};
}


