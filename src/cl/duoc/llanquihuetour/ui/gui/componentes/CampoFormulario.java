package cl.duoc.llanquihuetour.ui.gui.componentes;

import cl.duoc.llanquihuetour.ui.gui.tema.TemaVisual;

import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Insets;
import java.io.Serial;
import java.util.Objects;

/**
 * Componente visual reutilizable que presenta una etiqueta
 * asociada a un control de entrada.
 * <p>
 * Aplica una configuración visual uniforme a los campos
 * de los formularios y facilita su accesibilidad.
 */
public class CampoFormulario extends JPanel {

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