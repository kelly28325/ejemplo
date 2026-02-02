package ec.edu.espe.usuarios.services;

import ec.edu.espe.usuarios.dtos.CreateMedicoDto;
import ec.edu.espe.usuarios.entities.Medico;
import ec.edu.espe.usuarios.entities.Paciente;

import java.util.List;
import java.util.UUID;

public interface MedicoService {

    Medico create(CreateMedicoDto dto);

    List<Medico> findAll();

    Medico findByIdentificacion(String identificacion);

    Medico getById(UUID id);

    List<Medico> getAll();

    Medico getByIdentificacion(String identificacion);
}
