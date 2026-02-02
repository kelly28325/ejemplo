package ec.edu.espe.usuarios.repository;

import ec.edu.espe.usuarios.entities.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface PacienteRepository extends JpaRepository<Paciente, UUID> {

    Paciente findByIdentificacion(String identificacion);

    Optional<Paciente> existsByIdentificacion(String identificacion);

    String id(UUID id);
}
