package cl.duoc.llanquihuetour.ui.gui.componentes;

import cl.duoc.llanquihuetour.ui.gui.tema.TemaVisual;

import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.io.Serial;

public class PanelRedondeado extends JPanel {

    @Serial
    private static final long serialVersionUID = 1L;

    // Configuración estándar de Swing; las subclases no redefinen estos métodos.
    @SuppressWarnings("this-escape")
    public PanelRedondeado() {
        setOpaque(false);
        setBackground(TemaVisual.SUPERFICIE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        try {
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int arco = TemaVisual.RADIO_BORDE * 2;
            int ancho = getWidth() - 1;
            int alto = getHeight() - 1;

            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, ancho, alto, arco, arco);

            g2.setColor(TemaVisual.BORDE);
            g2.drawRoundRect(0, 0, ancho, alto, arco, arco);
        } finally {
            g2.dispose();
        }
    }
}