package cl.duoc.llanquihuetour.exceptions;

import java.io.Serial;

/**
 * Indica que un campo de texto obligatorio es nulo, vacío o está compuesto solo por espacios.
 */
public class CampoVacioException extends IllegalArgumentException {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Crea el mensaje de validación para un campo obligatorio.
     *
     * @param campo etiqueta del campo utilizada en el mensaje
     */
    public CampoVacioException(String campo) {
        super("El campo " + campo + " no puede estar vacío.");
    }
}