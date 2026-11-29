package cl.duoc.llanquihuetour.ui;

import cl.duoc.llanquihuetour.data.GestorServicios;
import cl.duoc.llanquihuetour.data.LectorEmpleados;
import cl.duoc.llanquihuetour.exceptions.FinEntradaException;
import cl.duoc.llanquihuetour.model.Empleado;
import cl.duoc.llanquihuetour.model.ServicioTuristico;
import cl.duoc.llanquihuetour.service.ServicioEmpleados;
import cl.duoc.llanquihuetour.service.ServicioCatalogoTuristico;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.List;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Inicializa los datos y las dependencias compartidas de los menús de Llanquihue Tour.
 * Mantiene un único {@link java.util.Scanner} durante la sesión.
 *
 * @author Luis Antonio Julio Saurith
 */
public class Main {

    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    /**
     * Carga empleados desde {@code resources/empleados.csv}, crea el catálogo y abre el menú principal.
     * Un error al cargar el CSV evita el inicio de los menús. El EOF normal finaliza
     * la sesión con un mensaje; los fallos de lectura de consola se registran como errores.
     * Al terminar se cierra el Scanner y su entrada estándar.
     *
     * @param args argumentos de línea de comandos, no utilizados
     */
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {

            LectorConsola lector = new LectorConsola(scanner);

            LectorEmpleados lectorEmpleados = new LectorEmpleados();
            GestorServicios gestorServicios = new GestorServicios();

            List<Empleado> empleados = lectorEmpleados.leerEmpleados("resources/empleados.csv");
            List<ServicioTuristico> servicios = gestorServicios.crearServicios();

            ServicioEmpleados servicioEmpleados = new ServicioEmpleados();
            ServicioCatalogoTuristico servicioCatalogoTuristico = new ServicioCatalogoTuristico();

            MenuEmpleados menuEmpleados = new MenuEmpleados(lector, servicioEmpleados, empleados);
            MenuServicios menuServicios = new MenuServicios(lector, servicioCatalogoTuristico, servicios);

            MenuPrincipal menuPrincipal = new MenuPrincipal(lector, menuEmpleados, menuServicios);

            menuPrincipal.mostrar();

        } catch (FinEntradaException e) {
            Consola.imprimirSaltoLinea();
            Consola.imprimir("Fin de la entrada. Cerrando Llanquihue Tour.");
        } catch (UncheckedIOException e) {
            LOGGER.log(Level.SEVERE, "No se pudo leer la entrada de consola.", e);
            Consola.imprimirError("No se pudo continuar: error de lectura de consola.");
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "No se pudo cargar el archivo de empleados.", e);
            Consola.imprimirError("No se pudo iniciar Llanquihue Tour.");
        }
    }
}
