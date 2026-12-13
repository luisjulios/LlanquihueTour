package cl.duoc.llanquihuetour.ui;

import cl.duoc.llanquihuetour.model.AtributoServicio;
import cl.duoc.llanquihuetour.model.InformacionServicio;
import cl.duoc.llanquihuetour.model.TipoServicio;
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
        String titulo = informacion.tipo().getEtiqueta().toUpperCase(Locale.ROOT);

        NumberFormat formatoMoneda = NumberFormat.getCurrencyInstance(LOCALE_CHILE);

        String duracion = String.format(LOCALE_CHILE, "%.2f horas", informacion.duracionHoras());
        String precio = ColorConsola.colorear(formatoMoneda.format(informacion.precio()), ColorConsola.VERDE);

        Consola.imprimir("══════ %s ══════".formatted(titulo), color);

        imprimirAtributo("Nombre", informacion.nombre());
        imprimirAtributo("Duración", duracion);
        imprimirAtributo("Precio", precio);

        for (AtributoServicio atributo : informacion.atributosEspecificos()) {
            imprimirAtributo(atributo.nombre(), atributo.valor());
        }

        Consola.imprimir("═".repeat(32), color);
        Consola.imprimirSaltoLinea();
    }

    /**
     * Imprime un atributo con su etiqueta y valor alineados.
     *
     * @param nombre etiqueta descriptiva del atributo
     * @param valor  representación textual del valor
     */
    private static void imprimirAtributo(String nombre, String valor) {
        Consola.imprimir("%-20s : %s".formatted(nombre, valor));
    }

    /**
     * Determina el color asociado a cada tipo de servicio turístico.
     *
     * @param tipo categoría del servicio
     * @return código de color ANSI correspondiente
     */
    static String obtenerColor(TipoServicio tipo) {
        return switch (tipo) {
            case RUTA_GASTRONOMICA -> ColorConsola.AMARILLO;
            case PASEO_LACUSTRE -> ColorConsola.AZUL;
            case EXCURSION_CULTURAL -> ColorConsola.MAGENTA;
        };
    }
}