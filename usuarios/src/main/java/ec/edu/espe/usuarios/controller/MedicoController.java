package ec.edu.espe.usuarios.controller;


import ec.edu.espe.usuarios.dtos.CreateMedicoDto;
import ec.edu.espe.usuarios.dtos.CreatePacienteDto;
import ec.edu.espe.usuarios.entities.Medico;
import ec.edu.espe.usuarios.entities.Paciente;
import ec.edu.espe.usuarios.services.MedicoService;
import ec.edu.espe.usuarios.services.PacienteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/doctors")
@RequiredArgsConstructor
public class MedicoController {

    @Autowired
    private MedicoService service;

    @PostMapping("/")
    public ResponseEntity<Medico> createSpace(@Valid @RequestBody CreateMedicoDto dto) {
        return new ResponseEntity<>(service.create(dto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Medico> getById(@Valid @PathVariable UUID id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @GetMapping("/")
    public ResponseEntity<List<Medico>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/identificacion/{identificacion}")
    public ResponseEntity<Medico> getMedicoByIdentificacion(
            @PathVariable String identificacion) {
        return ResponseEntity.ok(service.getByIdentificacion(identificacion));
    }
}
