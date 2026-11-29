package cl.duoc.llanquihuetour.ui;

import cl.duoc.llanquihuetour.model.*;
import cl.duoc.llanquihuetour.data.GestorServicios;
import cl.duoc.llanquihuetour.utils.ColorConsola;

import java.util.List;
import java.util.logging.Logger;

/**
 * Punto de entrada de Llanquihue Tour. Muestra la bienvenida y obtiene
 * el catálogo mediante {@link GestorServicios}. Recorre la colección de
 * servicios turísticos y muestra cada instancia mediante polimorfismo
 * y la sobrescritura de {@code toString()}.
 *
 * @author Luis Antonio Julio Saurith
 */
public class Main {
    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    /**
     * Muestra el mensaje de bienvenida y obtiene el catálogo mediante
     * {@link GestorServicios#crearServicios()}. Recorre la colección de servicios
     * turísticos e imprime la información de cada instancia invocando
     * polimórficamente su implementación sobrescrita de {@code toString()}.
     *
     * @param args argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        Consola.imprimir("¡Bienvenido a Llanquihue Tour!", ColorConsola.CIAN);

        GestorServicios gestorServicios = new GestorServicios();
        List<ServicioTuristico> servicios = gestorServicios.crearServicios();


        servicios.forEach(servicio -> Consola.imprimir(servicio.toString().stripTrailing()));
    }
}
