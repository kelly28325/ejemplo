package ec.edu.espe.usuarios.services.impl;

import ec.edu.espe.usuarios.dtos.CreateMedicoDto;
import ec.edu.espe.usuarios.entities.Medico;
import ec.edu.espe.usuarios.entities.Paciente;
import ec.edu.espe.usuarios.repository.MedicoRepository;
import ec.edu.espe.usuarios.services.MedicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class MedicoServiceImpl implements MedicoService {

    @Autowired
    private MedicoRepository medicoRepository;

    @Override
    public Medico create(CreateMedicoDto dto) {

        Medico medico = Medico.builder()
                .identificacion(dto.getIdentificacion())
                .nombre(dto.getNombre())
                .apellido(dto.getApellido())
                .email(dto.getEmail())
                .telefono(dto.getTelefono())
                .especialidad(dto.getEspecialidad())
                .aniosExperiencia(dto.getAniosExperiencia())
                .registroProfesional(dto.getRegistroProfesional())
                .build();

        return medicoRepository.save(medico);
    }

    @Override
    public List<Medico> findAll() {
        return medicoRepository.findAll();
    }

    @Override
    public Medico findByIdentificacion(String identificacion) {

        if (medicoRepository.findByidentificacion(identificacion) == null) {
            throw new NullPointerException("Medico no encontrado");
        }
        return medicoRepository.findByidentificacion(identificacion);
    }


    @Override
    public Medico getById(UUID id) {
        return medicoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Medico no encontrado"));
    }


    @Override
    public List<Medico> getAll() {
        return medicoRepository.findAll();
    }

    @Override
    public Medico getByIdentificacion(String identificacion) {
        return medicoRepository.findByidentificacion(identificacion);
    }


}

