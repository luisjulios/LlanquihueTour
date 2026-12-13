package cl.duoc.llanquihuetour.ui.gui.componentes;

import cl.duoc.llanquihuetour.ui.gui.tema.TemaVisual;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.io.Serial;
import java.util.Objects;

/**
 * Componente visual reutilizable que agrupa las acciones
 * de limpieza y registro de un formulario.
 * <p>
 * Delega el comportamiento de los botones mediante acciones
 * proporcionadas externamente, sin depender del modelo de negocio.
 */
public final class AccionesFormulario extends JPanel {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Construye el panel de acciones del formulario.
     *
     * @param textoRegistrar texto del botón principal de registro
     * @param alLimpiar      acción ejecutada al limpiar el formulario
     * @param alRegistrar    acción ejecutada al registrar la entidad
     * @throws NullPointerException si alguno de los parámetros es nulo
     */
    public AccionesFormulario(String textoRegistrar, Runnable alLimpiar, Runnable alRegistrar) {
        Objects.requireNonNull(textoRegistrar, "El texto del botón de registro no puede ser nulo");

        Objects.requireNonNull(alLimpiar, "La acción de limpieza no puede ser nula");
        Objects.requireNonNull(alRegistrar, "La acción de registro no puede ser nula");

        setLayout(new FlowLayout(FlowLayout.RIGHT, TemaVisual.ESPACIO_SM, 0));
        setOpaque(false);

        JButton botonLimpiar = crearBoton("Limpiar", false);
        JButton botonRegistrar = crearBoton(textoRegistrar, true);

        botonLimpiar.addActionListener(evento -> alLimpiar.run());
        botonRegistrar.addActionListener(evento -> alRegistrar.run());

        add(botonLimpiar);
        add(botonRegistrar);
    }

    private JButton crearBoton(String texto, boolean principal) {
        JButton boton = new BotonRedondeado(texto);

        Color fondo = principal ? TemaVisual.PRIMARIO : TemaVisual.PRIMARIO_CLARO;
        Color colorTexto = principal ? TemaVisual.SUPERFICIE : TemaVisual.PRIMARIO;

        boton.setFont(TemaVisual.FUENTE_BOTON);
        boton.setBackground(fondo);
        boton.setForeground(colorTexto);

        boton.setBorder(BorderFactory.createEmptyBorder(
                TemaVisual.ESPACIO_SM,
                TemaVisual.ESPACIO_LG,
                TemaVisual.ESPACIO_SM,
                TemaVisual.ESPACIO_LG
        ));

        boton.setPreferredSize(new Dimension(
                boton.getPreferredSize().width,
                TemaVisual.ALTO_BOTON
        ));

        boton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        return boton;
    }
}