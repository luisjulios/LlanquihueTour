package cl.duoc.llanquihuetour.ui;

import cl.duoc.llanquihuetour.exceptions.CampoVacioException;
import cl.duoc.llanquihuetour.exceptions.FinEntradaException;
import cl.duoc.llanquihuetour.utils.Validador;

import java.io.UncheckedIOException;
import java.util.Scanner;

/**
 * Lee y valida entradas mediante un {@link Scanner} compartido.
 * No cierra el lector recibido: su ciclo de vida corresponde a quien lo crea.
 * El fin normal de la entrada se propaga como {@link FinEntradaException};
 * un fallo de lectura se propaga como {@link UncheckedIOException}.
 */
public final class LectorConsola {

    private final Scanner scanner;

    /**
     * Recibe el lector compartido sin cerrarlo ni validar aquí su referencia.
     *
     * @param scanner lector no nulo cuyo ciclo de vida gestiona el llamador
     */
    public LectorConsola(Scanner scanner) {
        this.scanner = scanner;
    }

    /**
     * Lee una línea y distingue EOF de los errores de lectura que Scanner conserva internamente.
     *
     * @param mensaje solicitud mostrada antes de esperar la entrada
     * @return línea disponible, incluso si está vacía o no termina en salto de línea
     * @throws FinEntradaException  si no quedan líneas y no hubo un error de lectura
     * @throws UncheckedIOException si el Scanner registra un fallo de lectura
     */
    private String leerLinea(String mensaje) {
        Consola.imprimirSolicitud(mensaje);
        boolean hayLinea = scanner.hasNextLine();

        if (scanner.ioException() != null) {
            throw new UncheckedIOException("No se pudo leer la entrada de consola.", scanner.ioException());
        }
        if (!hayLinea) {
            throw new FinEntradaException();
        }

        return scanner.nextLine();
    }

    /**
     * Solicita texto hasta recibir una línea no vacía ni en blanco.
     *
     * @param mensaje solicitud mostrada sin salto de línea
     * @return texto original, incluidos los espacios exteriores
     * @throws FinEntradaException   si se agota la entrada normalmente
     * @throws UncheckedIOException  si falla la lectura de consola
     * @throws IllegalStateException si el Scanner está cerrado
     * @throws NullPointerException  si se construyó el lector con un Scanner nulo
     */
    public String leerTexto(String mensaje) {
        while (true) {
            String texto = leerLinea(mensaje);

            try {
                return Validador.validarTexto(texto, "Texto");
            } catch (CampoVacioException e) {
                Consola.imprimirError(e.getMessage());
            }
        }
    }

    /**
     * Solicita un entero; recorta extremos y reintenta ante texto inválido o desbordamiento.
     *
     * @param mensaje solicitud mostrada sin salto de línea
     * @return entero leído
     * @throws FinEntradaException   si se agota la entrada normalmente
     * @throws UncheckedIOException  si falla la lectura de consola
     * @throws IllegalStateException si el Scanner está cerrado
     * @throws NullPointerException  si se construyó el lector con un Scanner nulo
     */
    public int leerEntero(String mensaje) {
        while (true) {
            String texto = leerLinea(mensaje);

            try {
                return Integer.parseInt(texto.trim());
            } catch (NumberFormatException e) {
                Consola.imprimirError("Debe ingresar un número entero válido.");
            }
        }
    }

    /**
     * Solicita un entero dentro de un intervalo inclusivo y reintenta si queda fuera de rango.
     *
     * @param mensaje solicitud mostrada sin salto de línea
     * @param minimo  límite inferior inclusivo
     * @param maximo  límite superior inclusivo
     * @return opción dentro del intervalo indicado
     * @throws IllegalArgumentException si el mínimo supera al máximo
     * @throws FinEntradaException      si se agota la entrada normalmente
     * @throws UncheckedIOException     si falla la lectura de consola
     * @throws IllegalStateException    si el Scanner está cerrado
     * @throws NullPointerException     si se construyó el lector con un Scanner nulo
     */
    public int leerOpcion(String mensaje, int minimo, int maximo) {
        if (minimo > maximo) {
            throw new IllegalArgumentException("El mínimo no puede ser mayor que el máximo");
        }
        while (true) {
            int opcion = leerEntero(mensaje);

            if (opcion < minimo || opcion > maximo) {
                Consola.imprimirError("Debes seleccionar una opción entre %d y %d".formatted(minimo, maximo));
                continue;
            }

            return opcion;
        }
    }
}
