package cl.duoc.llanquihuetour.ui.gui.componentes;

import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;
import java.util.regex.Pattern;

/**
 * Limita la longitud y, opcionalmente, los caracteres de un documento de texto.
 * Rechaza la edición completa si el resultado es inválido, sin truncar lo pegado.
 * Siempre admite el texto vacío para permitir el borrado y la limpieza.
 */
public final class FiltroTexto extends DocumentFilter {
    private final int longitudMaxima;
    private final Pattern patron;

    /**
     * Configura las restricciones del contenido completo del campo.
     *
     * @param longitudMaxima longitud máxima positiva
     * @param patron expresión regular admitida, o null para no restringir caracteres
     * @throws IllegalArgumentException si el límite no es positivo o el patrón es inválido
     */
    public FiltroTexto(int longitudMaxima, String patron) {
        if (longitudMaxima <= 0) {
            throw new IllegalArgumentException("La longitud máxima debe ser positiva.");
        }
        this.longitudMaxima = longitudMaxima;
        this.patron = patron == null ? null : Pattern.compile(patron);
    }

    /** {@inheritDoc} */
    @Override
    public void insertString(FilterBypass documento, int posicion, String texto, AttributeSet atributos)
            throws BadLocationException {
        replace(documento, posicion, 0, texto, atributos);
    }

    /** {@inheritDoc} */
    @Override
    public void replace(FilterBypass documento, int posicion, int longitud, String texto, AttributeSet atributos)
            throws BadLocationException {
        String actual = documento.getDocument().getText(0, documento.getDocument().getLength());
        String reemplazo = texto == null ? "" : texto;
        String resultado = actual.substring(0, posicion) + reemplazo + actual.substring(posicion + longitud);

        if (resultado.length() <= longitudMaxima
                && (resultado.isEmpty() || patron == null || patron.matcher(resultado).matches())) {
            documento.replace(posicion, longitud, reemplazo, atributos);
        }
    }
}
