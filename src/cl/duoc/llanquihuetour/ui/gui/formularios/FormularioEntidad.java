package cl.duoc.llanquihuetour.ui.gui.formularios;

import cl.duoc.llanquihuetour.data.GestorEntidades;
import cl.duoc.llanquihuetour.ui.gui.componentes.AccionesFormulario;
import cl.duoc.llanquihuetour.ui.gui.componentes.IconoVectorial;
import cl.duoc.llanquihuetour.ui.gui.componentes.PanelRedondeado;
import cl.duoc.llanquihuetour.ui.gui.tema.TemaVisual;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSeparator;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.io.Serial;
import java.util.Objects;

/** Define la estructura visual y la secuencia de construcción de los formularios de entidades. */
public abstract class FormularioEntidad extends PanelRedondeado {

    @Serial
    private static final long serialVersionUID = 1L;

    @SuppressWarnings("serial")
    protected final GestorEntidades gestorEntidades;

    /** Conserva el gestor compartido sin invocar operaciones de las subclases. */
    protected FormularioEntidad(GestorEntidades gestorEntidades) {
        this.gestorEntidades = Objects.requireNonNull(gestorEntidades, "El gestor de entidades no puede ser nulo");
    }

    /** Construye el formulario una vez inicializados los campos de la subclase. */
    protected final void construir(String titulo, String descripcion,
                                    IconoVectorial.Tipo icono, String textoBoton) {
        configurarPanel();
        configurarEncabezado(titulo, descripcion, icono);
        add(crearContenido(), BorderLayout.CENTER);
        configurarAcciones(textoBoton);
    }

    /** Crea los campos específicos y su distribución. */
    protected abstract JComponent crearContenido();

    /** Valida y registra la entidad específica. */
    protected abstract void registrar();

    /** Restablece los campos y el foco inicial. */
    protected abstract void limpiarFormulario();

    private void configurarPanel() {
        setLayout(new BorderLayout(0, TemaVisual.ESPACIO_LG));
        setBorder(BorderFactory.createEmptyBorder(
                TemaVisual.ESPACIO_LG,
                TemaVisual.ESPACIO_LG,
                TemaVisual.ESPACIO_LG,
                TemaVisual.ESPACIO_LG
        ));
    }

    private void configurarEncabezado(String textoTitulo, String textoDescripcion, IconoVectorial.Tipo tipoIcono) {
        JPanel encabezado = new JPanel(new BorderLayout(TemaVisual.ESPACIO_MD, 0));
        encabezado.setOpaque(false);

        JLabel icono = new JLabel(new IconoVectorial(tipoIcono, 32));
        icono.setForeground(TemaVisual.PRIMARIO);

        JPanel textos = new JPanel();
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
        textos.setOpaque(false);

        JLabel titulo = new JLabel(textoTitulo);
        titulo.setFont(TemaVisual.FUENTE_SUBTITULO);
        titulo.setForeground(TemaVisual.TEXTO);
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel descripcion = new JLabel(textoDescripcion);
        descripcion.setFont(TemaVisual.FUENTE_CUERPO);
        descripcion.setForeground(TemaVisual.TEXTO_SECUNDARIO);
        descripcion.setAlignmentX(Component.LEFT_ALIGNMENT);

        textos.add(titulo);
        textos.add(Box.createVerticalStrut(TemaVisual.ESPACIO_XS));
        textos.add(descripcion);
        encabezado.add(icono, BorderLayout.WEST);
        encabezado.add(textos, BorderLayout.CENTER);
        add(encabezado, BorderLayout.NORTH);
    }

    private void configurarAcciones(String textoBoton) {
        JPanel acciones = new JPanel(new BorderLayout(0, TemaVisual.ESPACIO_MD));
        acciones.setOpaque(false);

        JSeparator separador = new JSeparator();
        separador.setForeground(TemaVisual.BORDE);
        acciones.add(separador, BorderLayout.NORTH);
        acciones.add(new AccionesFormulario(
                textoBoton,
                this::limpiarFormulario,
                this::registrar
        ), BorderLayout.CENTER);
        add(acciones, BorderLayout.SOUTH);
    }

    protected final JPanel crearSeccion(String texto, JPanel campos) {
        JPanel seccion = new JPanel(new BorderLayout(0, TemaVisual.ESPACIO_MD));
        seccion.setOpaque(false);
        seccion.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel titulo = new JLabel(texto);
        titulo.setFont(TemaVisual.FUENTE_BOTON);
        titulo.setForeground(TemaVisual.TEXTO);
        seccion.add(titulo, BorderLayout.NORTH);
        seccion.add(campos, BorderLayout.CENTER);
        seccion.setMaximumSize(new Dimension(Integer.MAX_VALUE, seccion.getPreferredSize().height));
        return seccion;
    }
}
