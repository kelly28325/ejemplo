package ec.edu.espe.usuarios.dtos;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateMedicoDto {
    @NotNull
    @Size(max = 10)
    private String identificacion;

    @NotBlank
    @Size(min = 1, max = 30)
    private String nombre;

    @NotBlank
    @Size(min = 1, max = 30)
    private String apellido;

    @NotBlank
    @Size(min = 1, max = 30)
    @Email
    private String email;

    @NotBlank
    @NotNull
    @Size(max = 10)
    private String telefono;

    @NotBlank
    @Size(min = 10, max = 50)
    private String especialidad;

    @NotBlank
    @NotNull
    @Size(min = 10, max = 50)
    private String registroProfesional;

    @NotBlank
    @Min(value = 0)
    @Max(value = 20)
    private int aniosExperiencia;
}
