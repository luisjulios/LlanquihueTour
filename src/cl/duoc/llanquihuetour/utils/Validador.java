package cl.duoc.llanquihuetour.utils;

import cl.duoc.llanquihuetour.exceptions.CampoVacioException;

/**
 * Reúne validaciones reutilizables de textos obligatorios, booleanos y números positivos.
 */
public class Validador {
    private Validador() {
    }

    /**
     * Valida un texto obligatorio sin normalizarlo ni recortar sus extremos.
     *
     * @param texto valor que se validará
     * @param tipo  etiqueta del campo para el mensaje de error
     * @return el texto original
     * @throws CampoVacioException si el texto es nulo, vacío o está en blanco
     */
    public static String validarTexto(String texto, String tipo) {
        if (texto == null || texto.isBlank()) {
            throw new CampoVacioException(tipo);
        }
        return texto;
    }

    /**
     * Convierte exclusivamente {@code true} o {@code false}, ignorando mayúsculas y espacios exteriores.
     *
     * @param valor texto que se convertirá
     * @return estado booleano indicado
     * @throws IllegalArgumentException si el texto es nulo o no corresponde a uno de los dos valores
     */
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

    /**
     * Valida un número estrictamente positivo.
     *
     * @param valor número que se validará
     * @param tipo  etiqueta del campo para el mensaje de error
     * @return el mismo valor recibido
     * @throws IllegalArgumentException si el valor es menor o igual que cero
     */
    public static int validarPositivo(int valor, String tipo) {
        if (valor <= 0) {
            throw new IllegalArgumentException("El campo " + tipo + " debe ser mayor a 0.");
        }

        return valor;
    }

    /**
     * Valida un número estrictamente positivo y finito.
     *
     * @param valor número que se validará
     * @param tipo  etiqueta del campo para el mensaje de error
     * @return el mismo valor recibido
     * @throws IllegalArgumentException si el valor no es finito o es menor o igual que cero
     */
    public static double validarPositivo(double valor, String tipo) {
        if (!Double.isFinite(valor) || valor <= 0) {
            throw new IllegalArgumentException("El campo " + tipo + " debe ser un número finito mayor a 0.");
        }

        return valor;
    }
}