package com.proyecto.fitpro.service.impl;

import com.proyecto.fitpro.model.Medico;
import com.proyecto.fitpro.repository.AdministradorRepository;
import com.proyecto.fitpro.service.AdministradorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AdministradorServiceImpl implements AdministradorService {

    @Autowired
    private AdministradorRepository administradorRepository;

    @Override
    public Medico crear(Medico administrador) {
        return administradorRepository.save(administrador);
    }

    @Override
    public List<Medico> obtenerTodos() {
        return administradorRepository.findAll();
    }

    @Override
    public Optional<Medico> obtenerPorId(Integer id) {
        return administradorRepository.findById(id);
    }

    @Override
    public Optional<Medico> obtenerPorEmail(String email) {
        return administradorRepository.findByEmail(email);
    }

    @Override
    public Optional<Medico> autenticar(String email, String telefono) {
        Optional<Medico> admin = administradorRepository.findByEmail(email);
        if (admin.isPresent() && admin.get().getTelefono().equals(telefono)) {
            return admin;
        }
        return Optional.empty();
    }

    @Override
    public Medico actualizar(Medico administrador) {
        return administradorRepository.save(administrador);
    }

    @Override
    public void eliminar(Integer id) {
        administradorRepository.deleteById(id);
    }
}
