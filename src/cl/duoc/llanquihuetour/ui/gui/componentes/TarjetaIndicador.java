package cl.duoc.llanquihuetour.ui.gui.componentes;

import cl.duoc.llanquihuetour.ui.gui.tema.TemaVisual;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.Box;
import java.awt.BorderLayout;
import java.awt.Component;
import java.io.Serial;

public final class TarjetaIndicador extends PanelRedondeado {
    @Serial
    private static final long serialVersionUID = 1L;

    private final JLabel etiquetaValor = new JLabel("0");

    public void actualizarValor(int valor) {
        etiquetaValor.setText(String.valueOf(valor));
    }

    public TarjetaIndicador(String titulo, String descripcion, IconoVectorial.Tipo tipoIcono) {
        configurarPanel();
        configurarContenido(titulo, descripcion, tipoIcono);
    }

    private void configurarPanel() {
        setLayout(new BorderLayout());
        setBackground(TemaVisual.SUPERFICIE);

        setBorder(BorderFactory.createEmptyBorder(
                TemaVisual.ESPACIO_LG,
                TemaVisual.ESPACIO_LG,
                TemaVisual.ESPACIO_LG,
                TemaVisual.ESPACIO_LG
        ));
    }

    private void configurarContenido(String titulo, String descripcion, IconoVectorial.Tipo tipoIcono) {
        JPanel contenido = new JPanel();
        contenido.setLayout(new BoxLayout(contenido, BoxLayout.Y_AXIS));
        contenido.setOpaque(false);

        JLabel etiquetaIcono = new JLabel(new IconoVectorial(tipoIcono, 24));
        etiquetaIcono.setForeground(TemaVisual.PRIMARIO);
        etiquetaIcono.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel etiquetaTitulo = new JLabel(titulo);
        etiquetaTitulo.setFont(TemaVisual.FUENTE_CUERPO);
        etiquetaTitulo.setForeground(TemaVisual.TEXTO_SECUNDARIO);
        etiquetaTitulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        etiquetaValor.setFont(TemaVisual.FUENTE_INDICADOR);
        etiquetaValor.setForeground(TemaVisual.TEXTO);
        etiquetaValor.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel etiquetaDescripcion = new JLabel(descripcion);
        etiquetaDescripcion.setFont(TemaVisual.FUENTE_AUXILIAR);
        etiquetaDescripcion.setForeground(TemaVisual.TEXTO_SECUNDARIO);
        etiquetaDescripcion.setAlignmentX(Component.LEFT_ALIGNMENT);

        contenido.add(etiquetaIcono);
        contenido.add(Box.createVerticalStrut(TemaVisual.ESPACIO_MD));
        contenido.add(etiquetaTitulo);
        contenido.add(Box.createVerticalStrut(TemaVisual.ESPACIO_MD));
        contenido.add(etiquetaValor);
        contenido.add(Box.createVerticalStrut(TemaVisual.ESPACIO_SM));
        contenido.add(etiquetaDescripcion);

        add(contenido, BorderLayout.CENTER);
    }
}