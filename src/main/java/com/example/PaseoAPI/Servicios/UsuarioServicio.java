package com.example.PaseoAPI.Servicios;

import com.example.PaseoAPI.Modelos.Usuario;
import com.example.PaseoAPI.ModelosRepositorios.iRepositorioUsuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UsuarioServicio {

    //Inyectando una dependencia al RepositorioUsuario

    @Autowired
    private iRepositorioUsuario repositorioUsuario;

    public boolean guardarUsuarioEnBD(Usuario datos){return false;
        //validar que datos me envian y si estos cumplen las reglas de negocio
        //guardar los datos en BD con ayuda del repositorio, modificar los datos en BD
    }


    public boolean modificarUsuarioENBD(Usuario datos, UUID id){return false;
        // //validar que datos me envian y si estos cumplen las reglas de negocio
    // modificar los datos que en BD con ayuda del repositorio
    }

    public boolean eliminarUsuarioEnBD(UUID id){ return false;
    //Buscar y validar si el ID que me envian existe
        //Elimino el registro en BD
    }

    public boolean buscarUsuariosEnBD(){return false; }
    //*** dependiendo del parametro de busqueda debo implementar validaciones
    //devuelvo los usuarios o usuario que encuentre en BD


}
