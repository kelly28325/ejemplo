package ec.edu.espe.usuarios.services;

import ec.edu.espe.usuarios.dtos.CreatePacienteDto;
import ec.edu.espe.usuarios.entities.Paciente;

import java.util.List;
import java.util.UUID;

public interface PacienteService {
    Paciente create(CreatePacienteDto dto);

    Paciente update(UUID id, CreatePacienteDto dto); // se utiliza el mismo dto para crear y actualizar

    String delete(UUID id);

    Paciente getById(UUID id);

    Paciente getByIdentificacion(String identificacion);

    List<Paciente> getAll();
}
