package cl.duoc.llanquihuetour.ui.gui.componentes;

import javax.swing.Icon;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.BasicStroke;
import java.awt.RenderingHints;
import java.awt.geom.Path2D;
import java.util.Objects;

/**
 * Representa un icono vectorial para las opciones del menú lateral.
 * Utiliza Java 2D para dibujar figuras escalables sin depender
 * de imágenes ni bibliotecas externas.
 */
public final class IconoMenu implements Icon {

    /**
     * Define los tipos de iconos disponibles para la navegación.
     */
    public enum Tipo {
        INICIO,
        REGISTRO,
        ENTIDADES,
        INDICADORES,
        ACERCA_DE
    }

    private final Tipo tipo;
    private final int tamanio;

    /**
     * Crea un icono del tipo y tamaño especificados.
     *
     * @param tipo    tipo de icono que se dibujará
     * @param tamanio ancho y alto del icono en píxeles
     * @throws NullPointerException     si el tipo es nulo
     * @throws IllegalArgumentException si el tamaño no es positivo
     */
    public IconoMenu(Tipo tipo, int tamanio) {
        this.tipo = Objects.requireNonNull(tipo);

        if (tamanio <= 0) {
            throw new IllegalArgumentException("El tamaño debe ser positivo");
        }

        this.tamanio = tamanio;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getIconWidth() {
        return tamanio;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getIconHeight() {
        return tamanio;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void paintIcon(Component componente, Graphics g, int x, int y) {
        Graphics2D g2 = (Graphics2D) g.create();

        try {
            g2.translate(x, y);
            g2.scale(tamanio / 24.0, tamanio / 24.0);
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(componente.getForeground());
            g2.setStroke(new BasicStroke(1.8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

            switch (tipo) {
                case INICIO -> dibujarInicio(g2);
                case REGISTRO -> dibujarRegistro(g2);
                case ENTIDADES -> dibujarEntidades(g2);
                case INDICADORES -> dibujarIndicadores(g2);
                case ACERCA_DE -> dibujarAcercaDe(g2);
            }
        } finally {
            g2.dispose();
        }
    }

    private void dibujarInicio(Graphics2D g2) {
        Path2D casa = new Path2D.Double();

        casa.moveTo(3, 10);
        casa.lineTo(12, 3);
        casa.lineTo(21, 10);
        casa.lineTo(21, 21);
        casa.lineTo(3, 21);
        casa.closePath();

        g2.draw(casa);
        g2.drawRect(9, 14, 6, 7);
    }

    private void dibujarRegistro(Graphics2D g2) {
        g2.drawRoundRect(5, 5, 14, 16, 3, 3);
        g2.drawRoundRect(9, 2, 6, 5, 2, 2);
        g2.drawLine(8, 13, 16, 13);
        g2.drawLine(12, 9, 12, 17);
    }

    private void dibujarEntidades(Graphics2D g2) {
        g2.drawOval(5, 3, 7, 7);
        g2.drawRoundRect(2, 13, 13, 8, 5, 5);
        g2.drawArc(13, 3, 7, 7, -90, 180);
        g2.drawArc(14, 13, 8, 12, 0, 90);
        g2.drawLine(22, 19, 22, 21);
    }

    private void dibujarIndicadores(Graphics2D g2) {
        g2.drawRoundRect(3, 13, 4, 8, 2, 2);
        g2.drawRoundRect(10, 8, 4, 13, 2, 2);
        g2.drawRoundRect(17, 3, 4, 18, 2, 2);
    }

    private void dibujarAcercaDe(Graphics2D g2) {
        g2.drawOval(3, 3, 18, 18);
        g2.fillOval(11, 7, 2, 2);
        g2.drawLine(12, 11, 12, 17);
    }
}
