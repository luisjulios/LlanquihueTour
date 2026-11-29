package cl.duoc.llanquihuetour.utils;

/**
 * Centraliza los códigos ANSI y restablece el estilo al finalizar cada texto coloreado.
 * La visualización depende del soporte ANSI del entorno.
 */
public final class ColorConsola {

    public static final String RESET = "\u001B[0m";
    public static final String ROJO = "\u001B[31m";
    public static final String VERDE = "\u001B[32m";
    public static final String AMARILLO = "\u001B[33m";
    public static final String AZUL = "\u001B[34m";
    public static final String MAGENTA = "\u001B[35m";
    public static final String CIAN = "\u001B[36m";

    private ColorConsola() {
    }

    /**
     * Envuelve el texto con el código recibido y {@link #RESET}, sin validar ni limpiar su contenido.
     *
     * @param texto contenido que se coloreará
     * @param color secuencia ANSI que se antepondrá
     * @return concatenación del color, el texto y el restablecimiento de estilo
     */
    public static String colorear(String texto, String color) {
        return color + texto + RESET;
    }
}