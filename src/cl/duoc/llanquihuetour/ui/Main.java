package cl.duoc.llanquihuetour.ui;

import cl.duoc.llanquihuetour.data.GestorServicios;
import cl.duoc.llanquihuetour.data.LectorEmpleados;
import cl.duoc.llanquihuetour.exceptions.FinEntradaException;
import cl.duoc.llanquihuetour.model.Empleado;
import cl.duoc.llanquihuetour.model.ServicioTuristico;
import cl.duoc.llanquihuetour.service.ServicioEmpleados;
import cl.duoc.llanquihuetour.service.ServicioCatalogoTuristico;
import cl.duoc.llanquihuetour.ui.gui.VentanaPrincipal;
import cl.duoc.llanquihuetour.ui.gui.tema.ConfiguracionVisual;

import javax.swing.*;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.List;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Punto de entrada de Llanquihue Tour.
 * Inicializa los datos y las dependencias según el modo de ejecución.
 * Permite utilizar la interfaz gráfica, los menús interactivos de consola
 * y la demostración polimórfica del catálogo turístico.
 * Mantiene un único {@link Scanner} durante la sesión interactiva.
 *
 * @author Luis Antonio Julio Saurith
 */
public class Main {

    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    private static final int EXIT_SUCCESS = 0;
    private static final int EXIT_ERROR = 1;
    private static final int EXIT_INVALID_ARGUMENTS = 2;

    /**
     * Inicia la aplicación y comunica al sistema operativo los errores de ejecución.
     *
     * @param args argumentos de línea de comandos
     */
    public static void main(String[] args) {
        int codigoSalida = ejecutar(args);

        if (codigoSalida != EXIT_SUCCESS) {
            System.exit(codigoSalida);
        }
    }

    /**
     * Determina el modo de ejecución a partir de los argumentos recibidos.
     *
     * @param args argumentos de línea de comandos
     * @return código de salida correspondiente al resultado de la ejecución
     */
    private static int ejecutar(String[] args) {
        if (args.length == 0) {
            return ejecutar(new String[]{"--gui"});
        }

        if (args.length == 1) {
            return switch (args[0]) {
                case "--catalogo" -> {
                    GestorServicios gestorServicios = new GestorServicios();
                    mostrarCatalogo(gestorServicios.crearServicios());
                    yield EXIT_SUCCESS;
                }
                case "--help" -> {
                    mostrarAyuda();
                    yield EXIT_SUCCESS;
                }
                case "--consola" -> ejecutarModoInteractivo();
                case "--gui" -> {
                    SwingUtilities.invokeLater(() -> {
                        ConfiguracionVisual.aplicar();

                        GestorServicios gestorServicios = new GestorServicios();
                        List<ServicioTuristico> servicios = gestorServicios.crearServicios();

                        VentanaPrincipal ventana = new VentanaPrincipal(servicios);
                        ventana.setVisible(true);
                    });

                    yield EXIT_SUCCESS;
                }
                default -> informarArgumentosInvalidos();
            };
        }

        return informarArgumentosInvalidos();
    }

    /**
     * Inicializa las dependencias y ejecuta los menús interactivos.
     * El EOF normal se considera una finalización exitosa.
     *
     * @return código de salida correspondiente al resultado de la sesión
     */
    private static int ejecutarModoInteractivo() {
        try (Scanner scanner = new Scanner(System.in)) {
            LectorConsola lector = new LectorConsola(scanner);
            LectorEmpleados lectorEmpleados = new LectorEmpleados();
            GestorServicios gestorServicios = new GestorServicios();

            List<Empleado> empleados = lectorEmpleados.leerEmpleados("resources/empleados.txt");
            List<ServicioTuristico> servicios = gestorServicios.crearServicios();

            ServicioEmpleados servicioEmpleados = new ServicioEmpleados();
            ServicioCatalogoTuristico servicioCatalogoTuristico = new ServicioCatalogoTuristico();

            MenuEmpleados menuEmpleados = new MenuEmpleados(lector, servicioEmpleados, empleados);
            MenuServicios menuServicios = new MenuServicios(lector, servicioCatalogoTuristico, servicios);

            MenuPrincipal menuPrincipal = new MenuPrincipal(lector, menuEmpleados, menuServicios);

            menuPrincipal.mostrar();

            return EXIT_SUCCESS;

        } catch (FinEntradaException e) {
            Consola.imprimirSaltoLinea();
            Consola.imprimir("Fin de la entrada. Cerrando Llanquihue Tour.");

            return EXIT_SUCCESS;

        } catch (UncheckedIOException e) {
            LOGGER.log(Level.SEVERE, "No se pudo leer la entrada de consola.", e);
            Consola.imprimirError("No se pudo continuar: error de lectura de consola.");

            return EXIT_ERROR;

        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "No se pudo cargar el archivo de empleados.", e);
            Consola.imprimirError("No se pudo iniciar Llanquihue Tour.");

            return EXIT_ERROR;
        }
    }

    /**
     * Demuestra el polimorfismo recorriendo una colección de servicios turísticos.
     *
     * @param servicios colección de servicios de diferentes especializaciones
     */
    private static void mostrarCatalogo(List<ServicioTuristico> servicios) {
        Consola.imprimirTitulo("CATÁLOGO DE SERVICIOS TURÍSTICOS");

        for (ServicioTuristico servicio : servicios) {
            PresentadorServicioTuristico.mostrar(servicio.obtenerInformacion());
        }
    }

    /**
     * Presenta los modos de ejecución disponibles.
     */
    private static void mostrarAyuda() {
        Consola.imprimirTitulo("AYUDA - LLANQUIHUE TOUR");

        Consola.imprimir("""
                Argumentos disponibles:
                
                  Sin argumentos  Inicia la interfaz gráfica.
                  --consola       Inicia el modo interactivo de consola.
                  --catalogo      Muestra el catálogo de servicios turísticos.
                  --gui           Inicia la interfaz gráfica.
                  --help          Muestra esta información.
                """.stripTrailing());

        Consola.imprimirSeparador();
    }

    /**
     * Informa que los argumentos recibidos no son válidos.
     *
     * @return código de salida de argumentos inválidos
     */
    private static int informarArgumentosInvalidos() {
        Consola.imprimirError("Los argumentos proporcionados no son válidos.");
        Consola.imprimirSaltoLinea();

        mostrarAyuda();

        return EXIT_INVALID_ARGUMENTS;
    }

}
