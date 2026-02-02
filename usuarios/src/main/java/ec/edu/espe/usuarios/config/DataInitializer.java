package ec.edu.espe.usuarios.config;

import ec.edu.espe.usuarios.entities.Medico;
import ec.edu.espe.usuarios.entities.Paciente;
import ec.edu.espe.usuarios.repository.MedicoRepository;
import ec.edu.espe.usuarios.repository.PacienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * Data initializer para crear datos base (mínimo 5 personas: médicos y pacientes).
 * Usa Builder (@SuperBuilder) en las entidades.
 */
@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    @Bean
    CommandLineRunner dataIniit(MedicoRepository medicoRepo, PacienteRepository pacienteRepo) {
        return args -> {
            // Inserta solo si no existen (por identificacion)
            var medicos = List.of(
                    Medico.builder()
                            .identificacion("1100000001")
                            .nombre("Ana")
                            .apellido("Vega")
                            .email("ana.vega@demo.com")
                            .telefono("0991111111")
                            .especialidad("Medicina General")
                            .aniosExperiencia(8)
                            .registroProfesional("MSP-REG-0001")
                            .build(),
                    Medico.builder()
                            .identificacion("1100000002")
                            .nombre("Carlos")
                            .apellido("Mena")
                            .email("carlos.mena@demo.com")
                            .telefono("0992222222")
                            .especialidad("Pediatría")
                            .aniosExperiencia(5)
                            .registroProfesional("MSP-REG-0002")
                            .build(),
                    Medico.builder()
                            .identificacion("1100000003")
                            .nombre("Lucía")
                            .apellido("Paredes")
                            .email("lucia.paredes@demo.com")
                            .telefono("0993333333")
                            .especialidad("Cardiología")
                            .aniosExperiencia(11)
                            .registroProfesional("MSP-REG-0003")
                            .build(),

                    // +5 médicos
                    Medico.builder()
                            .identificacion("1100000004")
                            .nombre("Javier")
                            .apellido("Salazar")
                            .email("javier.salazar@demo.com")
                            .telefono("0994444444")
                            .especialidad("Traumatología")
                            .aniosExperiencia(9)
                            .registroProfesional("MSP-REG-0004")
                            .build(),
                    Medico.builder()
                            .identificacion("1100000005")
                            .nombre("Valentina")
                            .apellido("Rivas")
                            .email("valentina.rivas@demo.com")
                            .telefono("0995555555")
                            .especialidad("Ginecología")
                            .aniosExperiencia(7)
                            .registroProfesional("MSP-REG-0005")
                            .build(),
                    Medico.builder()
                            .identificacion("1100000006")
                            .nombre("Andrés")
                            .apellido("Cevallos")
                            .email("andres.cevallos@demo.com")
                            .telefono("0996666666")
                            .especialidad("Dermatología")
                            .aniosExperiencia(6)
                            .registroProfesional("MSP-REG-0006")
                            .build(),
                    Medico.builder()
                            .identificacion("1100000007")
                            .nombre("Camila")
                            .apellido("Benítez")
                            .email("camila.benitez@demo.com")
                            .telefono("0997777777")
                            .especialidad("Neurología")
                            .aniosExperiencia(10)
                            .registroProfesional("MSP-REG-0007")
                            .build(),
                    Medico.builder()
                            .identificacion("1100000008")
                            .nombre("Ricardo")
                            .apellido("Guzmán")
                            .email("ricardo.guzman@demo.com")
                            .telefono("0998888888")
                            .especialidad("Oftalmología")
                            .aniosExperiencia(12)
                            .registroProfesional("MSP-REG-0008")
                            .build()
            );

            var pacientes = List.of(
                    Paciente.builder()
                            .identificacion("1100000101")
                            .nombre("Diego")
                            .apellido("Ortiz")
                            .email("diego.ortiz@demo.com")
                            .telefono("0981111111")
                            .seguro("IESS")
                            .contactoEmergencia("María Ortiz - 0980000001")
                            .build(),
                    Paciente.builder()
                            .identificacion("1100000102")
                            .nombre("Sofía")
                            .apellido("Alarcón")
                            .email("sofia.alarcon@demo.com")
                            .telefono("0982222222")
                            .seguro("Privado")
                            .contactoEmergencia("Jorge Alarcón - 0980000002")
                            .build(),

                    // +10 pacientes
                    Paciente.builder()
                            .identificacion("1100000103")
                            .nombre("Mateo")
                            .apellido("Villacís")
                            .email("mateo.villacis@demo.com")
                            .telefono("0983333333")
                            .seguro("IESS")
                            .contactoEmergencia("Paola Villacís - 0980000003")
                            .build(),
                    Paciente.builder()
                            .identificacion("1100000104")
                            .nombre("Valeria")
                            .apellido("Cárdenas")
                            .email("valeria.cardenas@demo.com")
                            .telefono("0984444444")
                            .seguro("Privado")
                            .contactoEmergencia("Luis Cárdenas - 0980000004")
                            .build(),
                    Paciente.builder()
                            .identificacion("1100000105")
                            .nombre("Sebastián")
                            .apellido("Maldonado")
                            .email("sebastian.maldonado@demo.com")
                            .telefono("0985555555")
                            .seguro("IESS")
                            .contactoEmergencia("Andrea Maldonado - 0980000005")
                            .build(),
                    Paciente.builder()
                            .identificacion("1100000106")
                            .nombre("Daniela")
                            .apellido("Sánchez")
                            .email("daniela.sanchez@demo.com")
                            .telefono("0986666666")
                            .seguro("Privado")
                            .contactoEmergencia("Marco Sánchez - 0980000006")
                            .build(),
                    Paciente.builder()
                            .identificacion("1100000107")
                            .nombre("Nicolás")
                            .apellido("Herrera")
                            .email("nicolas.herrera@demo.com")
                            .telefono("0987777777")
                            .seguro("IESS")
                            .contactoEmergencia("Carla Herrera - 0980000007")
                            .build(),
                    Paciente.builder()
                            .identificacion("1100000108")
                            .nombre("Isabella")
                            .apellido("Mora")
                            .email("isabella.mora@demo.com")
                            .telefono("0988888888")
                            .seguro("Privado")
                            .contactoEmergencia("Sergio Mora - 0980000008")
                            .build(),
                    Paciente.builder()
                            .identificacion("1100000109")
                            .nombre("Emilio")
                            .apellido("Pazmiño")
                            .email("emilio.pazmino@demo.com")
                            .telefono("0989999999")
                            .seguro("IESS")
                            .contactoEmergencia("Elena Pazmiño - 0980000009")
                            .build(),
                    Paciente.builder()
                            .identificacion("1100000110")
                            .nombre("Fernanda")
                            .apellido("Viteri")
                            .email("fernanda.viteri@demo.com")
                            .telefono("0981010101")
                            .seguro("Privado")
                            .contactoEmergencia("Álvaro Viteri - 0980000010")
                            .build(),
                    Paciente.builder()
                            .identificacion("1100000111")
                            .nombre("Gabriel")
                            .apellido("Aguirre")
                            .email("gabriel.aguirre@demo.com")
                            .telefono("0981112121")
                            .seguro("IESS")
                            .contactoEmergencia("Rosa Aguirre - 0980000011")
                            .build(),
                    Paciente.builder()
                            .identificacion("1100000112")
                            .nombre("Paula")
                            .apellido("López")
                            .email("paula.lopez@demo.com")
                            .telefono("0981212121")
                            .seguro("Privado")
                            .contactoEmergencia("Hugo López - 0980000012")
                            .build()
            );

            // Guardar médicos si no existen
            for (Medico m : medicos) {
                if (medicoRepo.findByidentificacion(m.getIdentificacion()) == null) {
                    medicoRepo.save(m);
                }
            }

            // Guardar pacientes si no existen
            for (Paciente p : pacientes) {
                if (pacienteRepo.findByIdentificacion(p.getIdentificacion()) == null) {
                    pacienteRepo.save(p);
                }
            }
        };
    }
}
