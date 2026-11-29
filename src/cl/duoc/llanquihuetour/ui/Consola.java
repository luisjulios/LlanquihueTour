package cl.duoc.llanquihuetour.ui;

import cl.duoc.llanquihuetour.utils.ColorConsola;

public final class Consola {

    private Consola() {
    }

    public static void imprimir(String mensaje) {
        System.out.println(mensaje);
    }

    public static void imprimir(String mensaje, String color) {
        imprimir(ColorConsola.colorear(mensaje, color));
    }
}