package com.proyecto.fitpro.repository;
import com.proyecto.fitpro.model.Medico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface AdministradorRepository extends JpaRepository<Medico, Integer> {

    Optional<Medico> findByEmail(String email);
}
