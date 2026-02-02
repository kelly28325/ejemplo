package ec.edu.espe.usuarios.controller;

import ec.edu.espe.usuarios.dtos.CreatePacienteDto;
import ec.edu.espe.usuarios.entities.Paciente;
import ec.edu.espe.usuarios.repository.PacienteRepository;
import ec.edu.espe.usuarios.services.PacienteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("api/pacientes")
public class PacienteController {

    @Autowired
    private PacienteService service;

    @PostMapping("/")
    public ResponseEntity<Paciente> createSpace(@Valid @RequestBody CreatePacienteDto dto) {
        return new ResponseEntity<>(service.create(dto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Paciente> getById(@Valid @PathVariable UUID id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @GetMapping("/")
    public ResponseEntity<List<Paciente>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/identificacion/{identificacion}")
    public ResponseEntity<Paciente> getPacienteByIdentificacion(
            @PathVariable String identificacion) {
        return ResponseEntity.ok(service.getByIdentificacion(identificacion));
    }

}
