package cl.duoc.llanquihuetour.utils;

import cl.duoc.llanquihuetour.exceptions.CampoVacioException;

public class Validador {
    private Validador() {}

    public static String validarTexto(String texto, String tipo) {
        if (texto == null || texto.isBlank()) {
            throw new CampoVacioException(tipo);
        }
        return texto;
    }

    public static boolean validarBooleano(String valor) {
        if (valor == null) {
            throw new IllegalArgumentException("El campo activo no puede ser nulo.");
        }

        String normalizado = valor.trim();

        if (!normalizado.equalsIgnoreCase("true") && !normalizado.equalsIgnoreCase("false")) {
            throw new IllegalArgumentException("El campo activo debe contener true o false.");
        }

        return Boolean.parseBoolean(normalizado);
    }

    public static int validarPositivo(int valor, String tipo) {
        if (valor <= 0) {
            throw new IllegalArgumentException("El campo " + tipo + " debe ser mayor a 0.");
        }

        return valor;
    }

    public static double validarPositivo(double valor, String tipo) {
        if (!Double.isFinite(valor) || valor <= 0) {
            throw new IllegalArgumentException("El campo " + tipo + " debe ser un número finito mayor a 0.");
        }

        return valor;
    }
}