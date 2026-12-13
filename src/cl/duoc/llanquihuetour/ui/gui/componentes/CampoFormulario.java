package cl.duoc.llanquihuetour.ui.gui.componentes;

import cl.duoc.llanquihuetour.ui.gui.tema.TemaVisual;

import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.JTextField;
import javax.swing.text.AbstractDocument;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Insets;
import java.awt.Rectangle;
import java.io.Serial;
import java.util.Objects;

/**
 * Componente visual reutilizable que presenta una etiqueta
 * asociada a un control de entrada.
 * <p>
 * Aplica una configuración visual uniforme a los campos
 * de los formularios y facilita su accesibilidad.
 */
public final class CampoFormulario extends JPanel {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Construye un campo de formulario con su etiqueta asociada.
     *
     * @param texto texto descriptivo de la etiqueta
     * @param campo componente de entrada que se desea presentar
     * @throws NullPointerException si alguno de los parámetros es nulo
     */
    public CampoFormulario(String texto, JComponent campo) {
        Objects.requireNonNull(texto, "El texto de la etiqueta no puede ser nulo");
        Objects.requireNonNull(campo, "El campo del formulario no puede ser nulo");

        setLayout(new BorderLayout(0, TemaVisual.ESPACIO_SM));
        setOpaque(false);

        JLabel etiqueta = new JLabel(texto);
        etiqueta.setFont(TemaVisual.FUENTE_CUERPO);
        etiqueta.setForeground(TemaVisual.TEXTO);
        etiqueta.setLabelFor(campo);

        add(etiqueta, BorderLayout.NORTH);
        configurarCampo(campo);
        add(campo, BorderLayout.CENTER);
    }

    /**
     * Construye un campo de texto limitado sin restringir sus caracteres.
     *
     * @param texto etiqueta del campo
     * @param campo control de texto
     * @param longitudMaxima longitud máxima positiva
     * @throws NullPointerException si la etiqueta o el control son nulos
     * @throws IllegalArgumentException si la longitud no es positiva
     */
    public CampoFormulario(String texto, JTextField campo, int longitudMaxima) {
        this(texto, campo, longitudMaxima, null);
    }

    /**
     * Construye un campo con restricciones de longitud y caracteres.
     * Utiliza el documento estándar de Swing para cubrir escritura, pegado y reemplazo.
     *
     * @param texto etiqueta del campo
     * @param campo control de texto con un documento derivado de AbstractDocument
     * @param longitudMaxima longitud máxima positiva
     * @param patron expresión regular admitida, o null para no restringir caracteres
     * @throws NullPointerException si la etiqueta o el control son nulos
     * @throws IllegalArgumentException si la longitud o el patrón no son válidos
     */
    public CampoFormulario(String texto, JTextField campo, int longitudMaxima, String patron) {
        this(texto, campo);
        ((AbstractDocument) campo.getDocument()).setDocumentFilter(new FiltroTexto(longitudMaxima, patron));
    }

    /** Muestra el error y devuelve el foco al campo, desplazándolo a la vista. */
    public static void mostrarError(JComponent campo, String mensaje) {
        JOptionPane.showMessageDialog(campo, mensaje, "Datos incorrectos", JOptionPane.WARNING_MESSAGE);
        SwingUtilities.invokeLater(() -> {
            campo.scrollRectToVisible(new Rectangle(campo.getSize()));
            campo.requestFocusInWindow();
        });
    }

    private void configurarCampo(JComponent campo) {
        campo.setFont(TemaVisual.FUENTE_CUERPO);
        campo.setForeground(TemaVisual.TEXTO);
        campo.setBackground(TemaVisual.SUPERFICIE);

        if (campo instanceof JTextField campoTexto) {
            campoTexto.setMargin(new Insets(
                    TemaVisual.ESPACIO_SM,
                    TemaVisual.ESPACIO_MD,
                    TemaVisual.ESPACIO_SM,
                    TemaVisual.ESPACIO_MD
            ));
        }

        campo.setPreferredSize(new Dimension(
                campo.getPreferredSize().width,
                TemaVisual.ALTO_CAMPO
        ));
    }

}