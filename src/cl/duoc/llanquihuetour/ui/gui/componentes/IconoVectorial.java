package cl.duoc.llanquihuetour.ui.gui.componentes;

import cl.duoc.llanquihuetour.ui.gui.tema.TemaVisual;

import javax.swing.Icon;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.BasicStroke;
import java.awt.RenderingHints;
import java.awt.geom.Path2D;
import java.util.Objects;

/**
 * Representa un icono vectorial para la navegación, los formularios y los indicadores.
 * Utiliza Java 2D para dibujar figuras escalables sin depender
 * de imágenes ni bibliotecas externas.
 */
public final class IconoVectorial implements Icon {

    /**
     * Define los tipos de iconos disponibles para los componentes gráficos.
     */
    public enum Tipo {
        INICIO,
        REGISTRO,
        ENTIDADES,
        TRANSPORTE,
        COLABORADORES,
        CLIENTES,
        RESERVAS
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
    public IconoVectorial(Tipo tipo, int tamanio) {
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
            g2.setColor(componente != null ? componente.getForeground() : TemaVisual.TEXTO);
            g2.setStroke(new BasicStroke(1.8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

            switch (tipo) {
                case INICIO -> dibujarInicio(g2);
                case REGISTRO -> dibujarRegistro(g2);
                case ENTIDADES -> dibujarEntidades(g2);
                case TRANSPORTE -> dibujarTransporte(g2);
                case COLABORADORES -> dibujarColaboradores(g2);
                case CLIENTES -> dibujarClientes(g2);
                case RESERVAS -> dibujarReservas(g2);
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

    private void dibujarTransporte(Graphics2D g2) {
        g2.drawRoundRect(4, 3, 16, 16, 4, 4);
        g2.drawLine(4, 12, 20, 12);
        g2.drawLine(12, 3, 12, 12);
        g2.fillOval(7, 15, 2, 2);
        g2.fillOval(15, 15, 2, 2);
        g2.drawLine(7, 19, 7, 22);
        g2.drawLine(17, 19, 17, 22);
    }

    private void dibujarColaboradores(Graphics2D g2) {
        Path2D figura = new Path2D.Double();

        figura.moveTo(2, 9);
        figura.lineTo(6, 5);
        figura.lineTo(10, 7);
        figura.lineTo(14, 5);
        figura.lineTo(22, 11);
        figura.lineTo(18, 17);
        figura.lineTo(12, 21);
        figura.lineTo(2, 13);
        figura.closePath();

        g2.draw(figura);
        g2.drawLine(10, 7, 7, 11);
        g2.drawLine(7, 11, 10, 13);
        g2.drawLine(10, 13, 14, 10);
        g2.drawLine(14, 10, 19, 15);
    }

    private void dibujarClientes(Graphics2D g2) {
        g2.drawOval(8, 3, 8, 8);
        g2.drawRoundRect(4, 14, 16, 8, 6, 6);
    }

    private void dibujarReservas(Graphics2D g2) {
        g2.drawRoundRect(3, 5, 18, 16, 4, 4);
        g2.drawLine(7, 2, 7, 8);
        g2.drawLine(17, 2, 17, 8);
        g2.drawLine(3, 10, 21, 10);
        g2.drawLine(8, 15, 11, 18);
        g2.drawLine(11, 18, 16, 13);
    }


}
