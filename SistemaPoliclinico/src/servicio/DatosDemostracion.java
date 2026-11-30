package servicio;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import modelo.*;

/** Carga datos ficticios para demostrar el sistema (no hay datos reales). */
public final class DatosDemostracion {

    private DatosDemostracion() { }

    /**
     * Carga 5 pacientes, 6 citas y 3 atenciones ficticias.
     *
     * @return true si cargó los datos; false si el gestor ya tenía pacientes
     */
    public static boolean cargar(GestorPoliclinico gestor) throws CitaDuplicadaException {
        if (!gestor.getPacientes().isEmpty()) {
            return false;
        }

        Paciente bianca = new PacienteAdulto("Bianca Choca", "78945612", "987654321", "Docente");
        Paciente jose = new PacienteAdulto("Jose Molina", "75894611", "987654322", "Contador");
        Paciente chris = new PacienteAdulto("Christian Jacinto", "78651233", "987654323", "Diseñadora");
        Paciente mateo = new PacienteNino("Mateo Rojas", "78945613", "987654324", 8, "Rosa Rojas");
        Paciente diego = new PacienteNino("Diego Paredes", "78945614", "987654325", 12, "Pedro Paredes");
        for (Paciente p : List.of(bianca,jose, chris, mateo, diego)) {
            gestor.registrarPaciente(p);
        }

        Cita c1 = new Cita("Dr. Ramírez", bianca, fecha(1, 9, 0));
        Cita c2 = new Cita("Dr. Ramírez", chris, fecha(1, 10, 0));
        Cita c3 = new Cita("Dr. Ramírez", mateo, fecha(2, 9, 30));
        Cita c4 = new Cita("Dra. Salazar", jose, fecha(1, 9, 0));
        Cita c5 = new Cita("Dra. Salazar", diego, fecha(2, 11, 0));
        Cita c6 = new Cita("Dra. Salazar", bianca, fecha(3, 15, 0));
        for (Cita c : List.of(c1, c2, c3, c4, c5, c6)) {
            gestor.programarCita(c);
        }

        atender(gestor, c1, "Control de rutina");
        atender(gestor, c3, "Control de crecimiento");
        atender(gestor, c4, "Limpieza de control");
        return true;
    }

    /** Fecha y hora a partir de hoy, para que las citas siempre queden en el futuro. */
    private static LocalDateTime fecha(int diasDesdeHoy, int hora, int minuto) {
        return LocalDate.now().plusDays(diasDesdeHoy).atTime(hora, minuto);
    }

    /** Registra la atención usando el tratamiento que corresponde al servicio del médico. */
    private static void atender(GestorPoliclinico gestor, Cita cita, String diagnostico) {
        Medico medico = gestor.buscarMedico(cita.getMedico())
                .orElseThrow(() -> new IllegalArgumentException("Médico no registrado: " + cita.getMedico()));
        gestor.registrarAtencion(cita, diagnostico,
                List.of(TratamientoFactory.crear(medico.getEspecialidad())));
    }
}