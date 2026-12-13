package cl.duoc.llanquihuetour.ui;

import cl.duoc.llanquihuetour.utils.ColorConsola;

/**
 * Centraliza la salida estándar y los colores semánticos de los mensajes de consola.
 */
public final class Consola {

    private Consola() {
    }

    public static void imprimir(String mensaje) {
        System.out.println(mensaje);
    }

    /**
     * Imprime una línea coloreada y restablece el estilo al terminar el mensaje.
     *
     * @param mensaje contenido que se mostrará
     * @param color   código ANSI aplicado al contenido
     */
    public static void imprimir(String mensaje, String color) {
        imprimir(ColorConsola.colorear(mensaje, color));
    }

    public static void imprimirExito(String mensaje) {
        imprimir(mensaje, ColorConsola.VERDE);
    }

    /**
     * Muestra el título en cian entre dos separadores.
     *
     * @param titulo texto del encabezado
     */
    public static void imprimirTitulo(String titulo) {
        imprimirSeparador();
        imprimir(titulo, ColorConsola.CIAN);
        imprimirSeparador();
    }

    public static void imprimirAdvertencia(String mensaje) {
        imprimir(mensaje, ColorConsola.AMARILLO);
    }

    public static void imprimirError(String mensaje) {
        imprimir(mensaje, ColorConsola.ROJO);
    }

    public static void imprimirSeparador() {
        imprimir("═".repeat(40), ColorConsola.CIAN);
    }

    /**
     * Muestra una solicitud sin salto final para escribir la respuesta a continuación.
     *
     * @param mensaje solicitud dirigida al usuario
     */
    public static void imprimirSolicitud(String mensaje) {
        System.out.print(mensaje);
    }

    public static void imprimirSaltoLinea() {
        System.out.println();
    }
}