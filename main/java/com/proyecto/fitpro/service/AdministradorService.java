package com.proyecto.fitpro.service;

import java.util.List;
import java.util.Optional;

import com.proyecto.fitpro.model.Medico;

public interface AdministradorService {
    
    Medico crear(Medico administrador);

    List<Medico> obtenerTodos();

    Optional<Medico> obtenerPorId(Integer id);

    Optional<Medico> obtenerPorEmail(String email);

    Optional<Medico> autenticar(String email, String telefono);

    Medico actualizar(Medico administrador);

    void eliminar(Integer id);
}
