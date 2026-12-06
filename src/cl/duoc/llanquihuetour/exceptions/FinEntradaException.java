package cl.duoc.llanquihuetour.exceptions;

import java.io.Serial;

/**
 * Señala el fin normal de la entrada de consola para finalizar la sesión desde Main.
 * No representa una entrada inválida ni un error de lectura.
 */
public final class FinEntradaException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Crea la señal de fin de entrada sin un error de lectura asociado.
     */
    public FinEntradaException() {
        super("Se alcanzó el fin de la entrada.");
    }
}
