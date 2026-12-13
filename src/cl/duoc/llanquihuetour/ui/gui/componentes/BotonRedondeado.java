package cl.duoc.llanquihuetour.ui.gui.componentes;

import cl.duoc.llanquihuetour.ui.gui.tema.TemaVisual;

import javax.swing.JButton;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.io.Serial;
import java.awt.BasicStroke;

/**
 * Botón personalizado con fondo redondeado e indicador visual de foco.
 * Conserva el comportamiento estándar de JButton y adapta su apariencia
 * al tema visual de la aplicación.
 */
public class BotonRedondeado extends JButton {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Crea un botón redondeado con el texto especificado.
     *
     * @param texto texto que se mostrará en el botón
     */
    public BotonRedondeado(String texto) {
        super(texto);

        setContentAreaFilled(false);
        setOpaque(false);
        setBorderPainted(true);
        setFocusPainted(false);
    }

    /**
     * Dibuja el fondo redondeado del botón y delega el renderizado
     * de su contenido al componente original.
     *
     * @param g contexto gráfico utilizado para dibujar el componente
     */
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();

        try {
            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            g2.setColor(getBackground());

            g2.fillRoundRect(
                    0,
                    0,
                    getWidth(),
                    getHeight(),
                    TemaVisual.RADIO_BORDE * 2,
                    TemaVisual.RADIO_BORDE * 2
            );
        } finally {
            g2.dispose();
        }

        super.paintComponent(g);
    }

    /**
     * Dibuja un contorno personalizado cuando el botón posee el foco,
     * facilitando la navegación mediante el teclado.
     *
     * @param g contexto gráfico utilizado para dibujar el borde
     */
    @Override
    protected void paintBorder(Graphics g) {
        if (!isFocusOwner()) {
            return;
        }

        Graphics2D g2 = (Graphics2D) g.create();

        try {
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(TemaVisual.PRIMARIO_CLARO);
            g2.setStroke(new BasicStroke(2f));

            g2.drawRoundRect(2, 2, getWidth() - 4, getHeight() - 4, TemaVisual.RADIO_BORDE * 2, TemaVisual.RADIO_BORDE * 2);
        } finally {
            g2.dispose();
        }
    }
}
