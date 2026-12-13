package cl.duoc.llanquihuetour.utils;

import cl.duoc.llanquihuetour.exceptions.CampoVacioException;

/**
 * Reúne validaciones de textos obligatorios, longitudes, dígitos, booleanos y números positivos.
 */
public class Validador {
    public static final int LONGITUD_MAXIMA_TEXTO = 50;
    public static final String PATRON_DIGITOS = "[0-9]+";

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
     * Valida un texto obligatorio con una longitud máxima, sin normalizarlo.
     *
     * @param texto          valor que se validará
     * @param tipo           etiqueta del campo para el mensaje de error
     * @param longitudMaxima cantidad máxima de caracteres
     * @return el texto original
     * @throws IllegalArgumentException si el texto está vacío o excede el límite
     */
    public static String validarTexto(String texto, String tipo, int longitudMaxima) {
        validarTexto(texto, tipo);
        if (texto.length() > longitudMaxima) {
            throw new IllegalArgumentException(
                    "El campo " + tipo + " no puede superar los " + longitudMaxima + " caracteres."
            );
        }
        return texto;
    }

    /**
     * Valida un texto obligatorio compuesto exclusivamente por dígitos del 0 al 9.
     * Conserva los ceros iniciales.
     *
     * @param texto          valor que se validará
     * @param tipo           etiqueta del campo para el mensaje de error
     * @param longitudMaxima cantidad máxima de dígitos
     * @return el texto original
     * @throws IllegalArgumentException si está vacío, excede el límite o contiene otros caracteres
     */
    public static String validarDigitos(String texto, String tipo, int longitudMaxima) {
        validarTexto(texto, tipo, longitudMaxima);
        if (!texto.matches(PATRON_DIGITOS)) {
            throw new IllegalArgumentException("El campo " + tipo + " solo puede contener dígitos del 0 al 9.");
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