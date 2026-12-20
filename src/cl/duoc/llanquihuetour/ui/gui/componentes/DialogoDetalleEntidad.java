package cl.duoc.llanquihuetour.ui.gui.componentes;

import cl.duoc.llanquihuetour.model.Cliente;
import cl.duoc.llanquihuetour.model.ColaboradorExterno;
import cl.duoc.llanquihuetour.model.GuiaTuristico;
import cl.duoc.llanquihuetour.model.Registrable;
import cl.duoc.llanquihuetour.model.Reserva;
import cl.duoc.llanquihuetour.model.Vehiculo;
import cl.duoc.llanquihuetour.ui.gui.tema.TemaVisual;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JTextArea;
import javax.swing.KeyStroke;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Window;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.Serial;
import java.util.Objects;

/**
 * Presenta el resumen polimórfico de una entidad en un diálogo modal
 * con el sistema de diseño de la aplicación.
 */
public final class DialogoDetalleEntidad extends JDialog {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Construye el diálogo sin mostrarlo. Debe ejecutarse desde el EDT.
     *
     * @param propietaria ventana respecto de la cual se centra y aplica la modalidad
     * @param entidad entidad cuyo resumen se mostrará
     * @throws NullPointerException si la entidad es nula
     */
    public DialogoDetalleEntidad(Window propietaria, Registrable entidad) {
        super(propietaria, ModalityType.DOCUMENT_MODAL);
        Objects.requireNonNull(entidad, "La entidad no puede ser nula");

        String titulo = switch (entidad) {
            case Cliente cliente -> "Detalle del cliente";
            case Reserva reserva -> "Detalle de la reserva";
            case GuiaTuristico guia -> "Detalle del guía turístico";
            case Vehiculo vehiculo -> "Detalle del vehículo";
            case ColaboradorExterno colaborador -> "Detalle del colaborador externo";
            default -> "Detalle de entidad";
        };
        IconoVectorial.Tipo tipoIcono = switch (entidad) {
            case Cliente cliente -> IconoVectorial.Tipo.CLIENTES;
            case Reserva reserva -> IconoVectorial.Tipo.RESERVAS;
            case GuiaTuristico guia -> IconoVectorial.Tipo.ENTIDADES;
            case Vehiculo vehiculo -> IconoVectorial.Tipo.TRANSPORTE;
            case ColaboradorExterno colaborador -> IconoVectorial.Tipo.COLABORADORES;
            default -> IconoVectorial.Tipo.ENTIDADES;
        };

        setTitle(titulo);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        configurarIconoVentana(tipoIcono);

        JPanel contenido = new JPanel(new BorderLayout(0, TemaVisual.ESPACIO_MD));
        contenido.setBackground(TemaVisual.SUPERFICIE);
        contenido.setBorder(BorderFactory.createEmptyBorder(
                TemaVisual.ESPACIO_LG, TemaVisual.ESPACIO_LG,
                TemaVisual.ESPACIO_LG, TemaVisual.ESPACIO_LG));
        contenido.add(crearEncabezado(titulo, tipoIcono), BorderLayout.NORTH);
        contenido.add(crearDetalle(entidad), BorderLayout.CENTER);
        contenido.add(crearAcciones(), BorderLayout.SOUTH);
        setContentPane(contenido);

        getRootPane().registerKeyboardAction(evento -> dispose(),
                KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
                JComponent.WHEN_IN_FOCUSED_WINDOW);
        setSize(520, 360);
        setMinimumSize(new Dimension(420, 300));
        setResizable(true);
    }

    private void configurarIconoVentana(IconoVectorial.Tipo tipo) {
        BufferedImage imagen = new BufferedImage(32, 32, BufferedImage.TYPE_INT_ARGB);
        var graficos = imagen.createGraphics();
        try {
            JLabel referencia = new JLabel();
            referencia.setForeground(TemaVisual.PRIMARIO);
            new IconoVectorial(tipo, 32).paintIcon(referencia, graficos, 0, 0);
        } finally {
            graficos.dispose();
        }
        setIconImage(imagen);
    }

    private JPanel crearEncabezado(String titulo, IconoVectorial.Tipo tipo) {
        JPanel encabezado = new JPanel(new BorderLayout(0, TemaVisual.ESPACIO_MD));
        encabezado.setOpaque(false);
        JPanel informacion = new JPanel(new BorderLayout(TemaVisual.ESPACIO_MD, 0));
        informacion.setOpaque(false);
        JLabel icono = new JLabel(new IconoVectorial(tipo, 32));
        icono.setForeground(TemaVisual.PRIMARIO);
        informacion.add(icono, BorderLayout.WEST);

        JPanel textos = new JPanel();
        textos.setOpaque(false);
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
        JLabel etiquetaTitulo = new JLabel(titulo);
        etiquetaTitulo.setFont(TemaVisual.FUENTE_SUBTITULO);
        etiquetaTitulo.setForeground(TemaVisual.TEXTO);
        etiquetaTitulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel subtitulo = new JLabel("Información de la entidad registrada");
        subtitulo.setFont(TemaVisual.FUENTE_CUERPO);
        subtitulo.setForeground(TemaVisual.TEXTO_SECUNDARIO);
        subtitulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        textos.add(etiquetaTitulo);
        textos.add(Box.createVerticalStrut(TemaVisual.ESPACIO_XS));
        textos.add(subtitulo);
        informacion.add(textos, BorderLayout.CENTER);

        JSeparator separador = new JSeparator();
        separador.setForeground(TemaVisual.BORDE);
        encabezado.add(informacion, BorderLayout.CENTER);
        encabezado.add(separador, BorderLayout.SOUTH);
        return encabezado;
    }

    private JScrollPane crearDetalle(Registrable entidad) {
        JTextArea detalle = new JTextArea(entidad.mostrarResumen().strip());
        detalle.setFont(TemaVisual.FUENTE_CUERPO);
        detalle.setForeground(TemaVisual.TEXTO);
        detalle.setBackground(TemaVisual.SUPERFICIE);
        detalle.setEditable(false);
        detalle.setLineWrap(true);
        detalle.setWrapStyleWord(true);
        detalle.setBorder(BorderFactory.createEmptyBorder(
                TemaVisual.ESPACIO_SM, TemaVisual.ESPACIO_SM,
                TemaVisual.ESPACIO_SM, TemaVisual.ESPACIO_SM));
        detalle.setCaretPosition(0);
        JScrollPane desplazamiento = new JScrollPane(detalle);
        desplazamiento.setBorder(BorderFactory.createEmptyBorder());
        desplazamiento.getViewport().setBackground(TemaVisual.SUPERFICIE);
        desplazamiento.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        desplazamiento.getVerticalScrollBar().setUnitIncrement(TemaVisual.ESPACIO_MD);
        return desplazamiento;
    }

    private JPanel crearAcciones() {
        JPanel acciones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        acciones.setOpaque(false);
        BotonRedondeado cerrar = new BotonRedondeado("Cerrar");
        cerrar.setFont(TemaVisual.FUENTE_BOTON);
        cerrar.setBackground(TemaVisual.PRIMARIO);
        cerrar.setForeground(TemaVisual.SUPERFICIE);
        cerrar.setBorder(BorderFactory.createEmptyBorder(
                TemaVisual.ESPACIO_SM, TemaVisual.ESPACIO_LG,
                TemaVisual.ESPACIO_SM, TemaVisual.ESPACIO_LG));
        cerrar.setPreferredSize(new Dimension(cerrar.getPreferredSize().width, TemaVisual.ALTO_BOTON));
        cerrar.addActionListener(evento -> dispose());
        acciones.add(cerrar);
        getRootPane().setDefaultButton(cerrar);
        return acciones;
    }

    /** Centra y presenta el diálogo modal. Debe ejecutarse desde el EDT. */
    public void mostrar() {
        setLocationRelativeTo(getOwner());
        setVisible(true);
    }
}
