package servicio;

import modelo.CitaDuplicadaException;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Pruebas de la carga de datos de demostración.
 */
public class DatosDemostracionTest {

    private GestorPoliclinico gestor;

    @Before
    public void preparar() {
        gestor = GestorPoliclinico.getInstancia();
        gestor.limpiarDatos();
    }

    @Test
    public void cargaPacientesCitasYAtenciones() throws CitaDuplicadaException {
        assertTrue(DatosDemostracion.cargar(gestor));
        assertEquals(5, gestor.getPacientes().size());
        assertEquals(6, gestor.getCitas().size());
        assertEquals(3, gestor.getAtenciones().size());
    }

    @Test
    public void noDuplicaLosDatosSiYaFueronCargados() throws CitaDuplicadaException {
        DatosDemostracion.cargar(gestor);
        assertFalse(DatosDemostracion.cargar(gestor));
        assertEquals(6, gestor.getCitas().size());
    }
}
