package ec.edu.espe.usuarios.services.impl;

import ec.edu.espe.usuarios.dtos.CreatePacienteDto;
import ec.edu.espe.usuarios.entities.Paciente;
import ec.edu.espe.usuarios.repository.PacienteRepository;
import ec.edu.espe.usuarios.services.PacienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PacienteServiceImpl implements PacienteService {

    @Autowired
    private PacienteRepository repository;

    @Override
    public Paciente create(CreatePacienteDto dto) {
        Paciente paciente = new Paciente();
        paciente.setIdentificacion(dto.getIdentificacion());
        paciente.setNombre(dto.getNombre());
        paciente.setApellido(dto.getApellido());
        paciente.setEmail(dto.getEmail());
        paciente.setTelefono(dto.getTelefono());
        paciente.setSeguro(dto.getSeguro());
        paciente.setContactoEmergencia(dto.getContactoEmergencia());
        return repository.save(paciente);
    }

    @Override
    public Paciente update(UUID id, CreatePacienteDto dto) {

        if (!repository.existsById(id)) {
            throw new NullPointerException("Paciente no encontrado");
        }

        Paciente p = Paciente.builder()
                .identificacion(dto.getIdentificacion())
                .nombre(dto.getNombre())
                .apellido(dto.getApellido())
                .email(dto.getEmail())
                .telefono(dto.getTelefono())
                .contactoEmergencia(dto.getContactoEmergencia())
                .seguro(dto.getSeguro())
                .build();
        p.setId(id);
        return repository.save(p);
    }

    @Override
    public String delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NullPointerException("Paciente no encontrado");
        }
        repository.deleteById(id);
        return "Paciente eliminado";
    }

    @Override
    public Paciente getById(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Paciente no encontrado"));
    }

    @Override
    public Paciente getByIdentificacion(String identificacion) {
        return repository.findByIdentificacion(identificacion);
    }

    @Override
    public List<Paciente> getAll() {
        return repository.findAll();
    }
}
