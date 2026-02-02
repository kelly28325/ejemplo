package ec.edu.espe.usuarios.entities;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor @AllArgsConstructor
@SuperBuilder
@Entity
@Table(name = "doctors")
@DiscriminatorValue("DOCTOR")
public class Medico extends Persona {
    @Column(nullable = false, length = 50)
    private String especialidad;

    @Column(nullable = true)
    private int aniosExperiencia;

    @Column(nullable = false, length = 50, unique = true)
    private String registroProfesional;
}
