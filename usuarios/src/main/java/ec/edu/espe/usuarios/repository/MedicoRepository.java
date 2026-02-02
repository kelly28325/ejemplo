package ec.edu.espe.usuarios.repository;

import ec.edu.espe.usuarios.entities.Medico;
import ec.edu.espe.usuarios.entities.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface MedicoRepository extends JpaRepository<Medico, UUID> {

    Medico findByidentificacion(String identificacion);

}
