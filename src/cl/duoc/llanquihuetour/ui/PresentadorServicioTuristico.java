package cl.duoc.llanquihuetour.ui;

import cl.duoc.llanquihuetour.model.InformacionServicio;
import cl.duoc.llanquihuetour.utils.ColorConsola;

import java.text.NumberFormat;
import java.util.Locale;
import java.util.Objects;

/**
 * Gestiona la presentación visual de los servicios turísticos en consola.
 */
public final class PresentadorServicioTuristico {

    private static final Locale LOCALE_CHILE = Locale.of("es", "CL");

    private PresentadorServicioTuristico() {
    }

    /**
     * Imprime la ficha del servicio con sus atributos, colores y formatos.
     *
     * @param informacion datos del servicio turístico
     * @throws NullPointerException si la información es nula
     */
    public static void mostrar(InformacionServicio informacion) {
        Objects.requireNonNull(informacion, "La información del servicio es requerida");

        String color = obtenerColor(informacion.tipo());
        NumberFormat formatoMoneda = NumberFormat.getCurrencyInstance(LOCALE_CHILE);

        String ficha = String.format(LOCALE_CHILE, """
                %-20s : %s
                %-20s : %.2f horas
                %-20s : %s
                %-20s : %s
                """,
                "Nombre", informacion.nombre(),
                "Duración", informacion.duracionHoras(),
                "Precio", ColorConsola.colorear(formatoMoneda.format(informacion.precio()), ColorConsola.VERDE),
                informacion.atributoEspecifico(), informacion.valorEspecifico()
        );

        Consola.imprimir("══════ %s ══════".formatted(informacion.tipo().toUpperCase(Locale.ROOT)), color);
        Consola.imprimir(ficha.stripTrailing());
        Consola.imprimir("═".repeat(32), color);
        Consola.imprimirSaltoLinea();
    }

    private static String obtenerColor(String tipo) {
        return switch (tipo) {
            case "Ruta gastronómica" -> ColorConsola.AMARILLO;
            case "Paseo lacustre" -> ColorConsola.AZUL;
            case "Excursión cultural" -> ColorConsola.MAGENTA;
            default -> ColorConsola.CIAN;
        };
    }
}