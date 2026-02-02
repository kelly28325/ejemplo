package ec.edu.espe.usuarios.entities;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@SuperBuilder
@Entity
@Table(name = "patients")
@DiscriminatorValue("PATIENT")
public class Paciente extends Persona {

    @Column(length = 50)
    private String seguro;

    @Column(length = 50)
    private String contactoEmergencia;
}
