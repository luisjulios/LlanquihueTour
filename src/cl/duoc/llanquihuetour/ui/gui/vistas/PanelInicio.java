package cl.duoc.llanquihuetour.ui.gui.vistas;

import cl.duoc.llanquihuetour.data.GestorEntidades;
import cl.duoc.llanquihuetour.model.Registrable;
import cl.duoc.llanquihuetour.ui.gui.componentes.BotonRedondeado;
import cl.duoc.llanquihuetour.ui.gui.componentes.IconoVectorial;
import cl.duoc.llanquihuetour.ui.gui.componentes.PanelRedondeado;
import cl.duoc.llanquihuetour.ui.gui.componentes.TarjetaIndicador;
import cl.duoc.llanquihuetour.ui.gui.componentes.TablaEntidades;
import cl.duoc.llanquihuetour.ui.gui.navegacion.Vista;
import cl.duoc.llanquihuetour.ui.gui.tema.TemaVisual;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.io.Serial;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * Representa la vista principal del sistema de gestión turística.
 * <p>
 * Presenta los indicadores operativos, el acceso al registro y las
 * entidades registradas en una tabla con acceso a sus resúmenes.
 * <p>
 * Utiliza un gestor de entidades compartido y delega las solicitudes
 * de navegación mediante una acción proporcionada externamente.
 */
public final class PanelInicio extends JPanel {

    @Serial
    private static final long serialVersionUID = 1L;
    // Este componente gráfico no se serializa.
    @SuppressWarnings("serial")
    private final GestorEntidades gestorEntidades;
    // Este componente gráfico no se serializa.
    @SuppressWarnings("serial")
    private final Consumer<Vista> alNavegar;

    private final TarjetaIndicador tarjetaGuias = new TarjetaIndicador(
            "Guías activos", "Guías turísticos en servicio", IconoVectorial.Tipo.ENTIDADES
    );

    private final TarjetaIndicador tarjetaTransporte = new TarjetaIndicador(
            "Capacidad de transporte", "Pasajeros disponibles", IconoVectorial.Tipo.TRANSPORTE
    );

    private final TarjetaIndicador tarjetaColaboradores = new TarjetaIndicador(
            "Colaboradores disponibles", "Colaboradores en servicio", IconoVectorial.Tipo.COLABORADORES
    );

    private final TarjetaIndicador tarjetaClientes = new TarjetaIndicador(
            "Clientes registrados", "Total de clientes", IconoVectorial.Tipo.CLIENTES
    );

    private final TarjetaIndicador tarjetaReservas = new TarjetaIndicador(
            "Reservas registradas", "Total de reservas", IconoVectorial.Tipo.RESERVAS
    );

    private final TablaEntidades tablaEntidades = new TablaEntidades();
    private final JLabel etiquetaTotalEntidades = new JLabel("0 entidades");
    private final JPanel contenidoEntidades = new JPanel(new BorderLayout());

    /**
     * Construye el panel de inicio e inicializa sus componentes visuales
     * con la información disponible en el gestor de entidades.
     *
     * @param gestorEntidades gestor compartido de entidades registradas
     * @param alNavegar       acción encargada de gestionar la navegación entre vistas
     * @throws NullPointerException si alguna de las dependencias es nula
     */
    public PanelInicio(GestorEntidades gestorEntidades, Consumer<Vista> alNavegar) {
        this.gestorEntidades = Objects.requireNonNull(gestorEntidades, "El gestor de entidades no puede ser nulo");
        this.alNavegar = Objects.requireNonNull(alNavegar, "La acción de navegación no puede ser nula");

        configurarPanel();
        configurarEncabezado();
        configurarContenido();
        actualizarContenido();
    }

    /**
     * Actualiza los indicadores, el total de entidades registradas
     * y la tabla de entidades a partir de los datos del gestor.
     * <p>
     * Debe ejecutarse desde el hilo de despacho de eventos de Swing (EDT).
     */
    public void actualizarContenido() {
        actualizarIndicadores();
        actualizarEntidades();
    }

    private void configurarPanel() {
        setLayout(new BorderLayout(0, TemaVisual.ESPACIO_LG));
        setBackground(TemaVisual.FONDO);
        setBorder(BorderFactory.createEmptyBorder(
                TemaVisual.ESPACIO_XL,
                TemaVisual.ESPACIO_XL,
                TemaVisual.ESPACIO_XL,
                TemaVisual.ESPACIO_XL
        ));
    }

    private void configurarEncabezado() {
        JPanel encabezado = new JPanel();
        encabezado.setLayout(new BoxLayout(encabezado, BoxLayout.Y_AXIS));
        encabezado.setOpaque(false);

        JLabel titulo = new JLabel("Panel de inicio");
        titulo.setFont(TemaVisual.FUENTE_TITULO);
        titulo.setForeground(TemaVisual.TEXTO);
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitulo = new JLabel("Bienvenido al sistema de gestión turística.");
        subtitulo.setFont(TemaVisual.FUENTE_CUERPO);
        subtitulo.setForeground(TemaVisual.TEXTO_SECUNDARIO);
        subtitulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        encabezado.add(titulo);
        encabezado.add(Box.createVerticalStrut(TemaVisual.ESPACIO_SM));
        encabezado.add(subtitulo);

        add(encabezado, BorderLayout.NORTH);
    }

    private void configurarContenido() {
        JPanel contenido = new JPanel();
        contenido.setLayout(new BoxLayout(contenido, BoxLayout.Y_AXIS));
        contenido.setOpaque(false);

        JPanel indicadores = crearPanelIndicadores();
        indicadores.setAlignmentX(Component.LEFT_ALIGNMENT);
        indicadores.setMaximumSize(new Dimension(Integer.MAX_VALUE, indicadores.getPreferredSize().height));

        JPanel accesosRapidos = crearPanelAccesosRapidos();
        accesosRapidos.setAlignmentX(Component.LEFT_ALIGNMENT);
        accesosRapidos.setMaximumSize(new Dimension(Integer.MAX_VALUE, accesosRapidos.getPreferredSize().height));

        JPanel entidadesRegistradas = crearPanelEntidadesRegistradas();
        entidadesRegistradas.setAlignmentX(Component.LEFT_ALIGNMENT);

        contenido.add(indicadores);
        contenido.add(Box.createVerticalStrut(TemaVisual.ESPACIO_LG));
        contenido.add(accesosRapidos);
        contenido.add(Box.createVerticalStrut(TemaVisual.ESPACIO_LG));
        contenido.add(entidadesRegistradas);

        add(contenido, BorderLayout.CENTER);
    }

    private JPanel crearPanelSeccion() {
        JPanel panel = new PanelRedondeado();
        panel.setLayout(new BorderLayout(0, TemaVisual.ESPACIO_LG));

        panel.setBorder(BorderFactory.createEmptyBorder(
                TemaVisual.ESPACIO_LG,
                TemaVisual.ESPACIO_LG,
                TemaVisual.ESPACIO_LG,
                TemaVisual.ESPACIO_LG
        ));

        return panel;
    }

    private JPanel crearPanelIndicadores() {
        JPanel indicadores = new JPanel(new GridLayout(2, 1, 0, TemaVisual.ESPACIO_MD));
        indicadores.setOpaque(false);

        JPanel indicadoresComerciales = new JPanel(new GridLayout(1, 2, TemaVisual.ESPACIO_MD, 0));
        indicadoresComerciales.setOpaque(false);

        indicadoresComerciales.add(tarjetaClientes);
        indicadoresComerciales.add(tarjetaReservas);

        JPanel indicadoresOperativos = new JPanel(new GridLayout(1, 3, TemaVisual.ESPACIO_MD, 0));
        indicadoresOperativos.setOpaque(false);

        indicadoresOperativos.add(tarjetaGuias);
        indicadoresOperativos.add(tarjetaTransporte);
        indicadoresOperativos.add(tarjetaColaboradores);

        indicadores.add(indicadoresComerciales);
        indicadores.add(indicadoresOperativos);

        return indicadores;
    }

    private JPanel crearPanelAccesosRapidos() {
        JPanel panel = crearPanelSeccion();

        JLabel titulo = new JLabel("Accesos rápidos");
        titulo.setFont(TemaVisual.FUENTE_SUBTITULO);
        titulo.setForeground(TemaVisual.TEXTO);

        JPanel botones = new JPanel(new GridLayout(1, 1, TemaVisual.ESPACIO_MD, 0));
        botones.setOpaque(false);

        botones.add(crearBotonAccesoRapido("Registrar entidad", Vista.REGISTRO, IconoVectorial.Tipo.REGISTRO));

        panel.add(titulo, BorderLayout.NORTH);
        panel.add(botones, BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearPanelEntidadesRegistradas() {
        JPanel panel = crearPanelSeccion();

        JPanel encabezado = new JPanel(new BorderLayout());
        encabezado.setOpaque(false);

        JLabel titulo = new JLabel("Entidades registradas");
        titulo.setFont(TemaVisual.FUENTE_SUBTITULO);
        titulo.setForeground(TemaVisual.TEXTO);

        etiquetaTotalEntidades.setFont(TemaVisual.FUENTE_AUXILIAR);
        etiquetaTotalEntidades.setForeground(TemaVisual.TEXTO_SECUNDARIO);

        encabezado.add(titulo, BorderLayout.WEST);
        encabezado.add(etiquetaTotalEntidades, BorderLayout.EAST);

        contenidoEntidades.setOpaque(false);

        panel.add(encabezado, BorderLayout.NORTH);
        panel.add(contenidoEntidades, BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearEstadoVacio() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);

        JLabel icono = new JLabel(new IconoVectorial(IconoVectorial.Tipo.ENTIDADES, 40));
        icono.setForeground(TemaVisual.PRIMARIO);
        icono.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel titulo = new JLabel("No hay entidades registradas");
        titulo.setFont(TemaVisual.FUENTE_BOTON);
        titulo.setForeground(TemaVisual.TEXTO);
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel descripcion = new JLabel("Registra tu primera entidad para comenzar.");
        descripcion.setFont(TemaVisual.FUENTE_AUXILIAR);
        descripcion.setForeground(TemaVisual.TEXTO_SECUNDARIO);
        descripcion.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(Box.createVerticalGlue());
        panel.add(icono);
        panel.add(Box.createVerticalStrut(TemaVisual.ESPACIO_MD));
        panel.add(titulo);
        panel.add(Box.createVerticalStrut(TemaVisual.ESPACIO_SM));
        panel.add(descripcion);
        panel.add(Box.createVerticalGlue());

        return panel;
    }

    private JButton crearBotonAccesoRapido(String texto, Vista vista, IconoVectorial.Tipo tipoIcono) {
        JButton boton = new BotonRedondeado(texto);

        boton.setBorder(BorderFactory.createEmptyBorder(
                TemaVisual.ESPACIO_SM,
                TemaVisual.ESPACIO_MD,
                TemaVisual.ESPACIO_SM,
                TemaVisual.ESPACIO_MD
        ));

        boton.setFont(TemaVisual.FUENTE_BOTON);
        boton.setBackground(TemaVisual.PRIMARIO);
        boton.setForeground(TemaVisual.SUPERFICIE);
        boton.setIcon(new IconoVectorial(tipoIcono, TemaVisual.TAMANIO_ICONO));
        boton.setIconTextGap(TemaVisual.ESPACIO_SM);
        boton.setPreferredSize(new Dimension(
                boton.getPreferredSize().width,
                TemaVisual.ALTO_BOTON + TemaVisual.ESPACIO_MD
        ));
        boton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        boton.addActionListener(evento -> alNavegar.accept(vista));

        return boton;
    }

    private void actualizarIndicadores() {
        tarjetaClientes.actualizarValor(gestorEntidades.obtenerClientes().size());
        tarjetaReservas.actualizarValor(gestorEntidades.obtenerReservas().size());
        tarjetaGuias.actualizarValor(gestorEntidades.contarGuiasActivos());
        tarjetaTransporte.actualizarValor(gestorEntidades.calcularCapacidadTransporteDisponible());
        tarjetaColaboradores.actualizarValor(gestorEntidades.contarColaboradoresDisponibles());
    }

    private void actualizarEntidades() {
        List<Registrable> entidades = gestorEntidades.obtenerEntidades().reversed();
        tablaEntidades.actualizarEntidades(entidades);
        int total = entidades.size();

        etiquetaTotalEntidades.setText(total + (total == 1 ? " entidad" : " entidades"));

        contenidoEntidades.removeAll();

        if (entidades.isEmpty()) {
            contenidoEntidades.add(crearEstadoVacio(), BorderLayout.CENTER);
        } else {
            contenidoEntidades.add(tablaEntidades, BorderLayout.CENTER);
        }

        contenidoEntidades.revalidate();
        contenidoEntidades.repaint();
    }

}
