package cl.duoc.llanquihuetour.ui.gui.vistas;

import cl.duoc.llanquihuetour.data.GestorEntidades;
import cl.duoc.llanquihuetour.ui.gui.tema.TemaVisual;
import cl.duoc.llanquihuetour.ui.gui.componentes.IconoVectorial;
import cl.duoc.llanquihuetour.ui.gui.componentes.BotonRedondeado;
import cl.duoc.llanquihuetour.ui.gui.componentes.PanelRedondeado;
import cl.duoc.llanquihuetour.ui.gui.formularios.TipoEntidad;
import cl.duoc.llanquihuetour.ui.gui.formularios.FormularioVehiculo;
import cl.duoc.llanquihuetour.ui.gui.formularios.FormularioGuiaTuristico;
import cl.duoc.llanquihuetour.ui.gui.formularios.FormularioColaboradorExterno;

import javax.swing.JButton;
import java.awt.CardLayout;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.util.EnumMap;
import java.util.Map;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import java.awt.Component;
import javax.swing.BorderFactory;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.io.Serial;
import java.util.Objects;

/**
 * Presenta los tres formularios de registro con un gestor de entidades compartido.
 */
public final class PanelRegistro extends JPanel {

    @Serial
    private static final long serialVersionUID = 1L;

    // Referencia de sesión: los componentes gráficos no se persisten mediante serialización.
    @SuppressWarnings("serial")
    private final GestorEntidades gestorEntidades;
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel panelFormularios = new JPanel(cardLayout);
    // Referencia de sesión: los componentes gráficos no se persisten mediante serialización.
    @SuppressWarnings("serial")
    private final Map<TipoEntidad, JButton> botones = new EnumMap<>(TipoEntidad.class);


    /**
     * Construye el selector y los formularios de las entidades registrables.
     *
     * @param gestorEntidades gestor compartido durante la sesión
     * @throws NullPointerException si el gestor es nulo
     */
    public PanelRegistro(GestorEntidades gestorEntidades) {
        this.gestorEntidades = Objects.requireNonNull(gestorEntidades, "El gestor de entidades no puede ser nulo");

        configurarPanel();
        configurarEncabezado();
        configurarContenido();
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

        JLabel titulo = new JLabel("Registrar entidad");
        titulo.setFont(TemaVisual.FUENTE_TITULO);
        titulo.setForeground(TemaVisual.TEXTO);
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitulo = new JLabel("Incorpora nuevos recursos al sistema de gestión turística.");
        subtitulo.setFont(TemaVisual.FUENTE_CUERPO);
        subtitulo.setForeground(TemaVisual.TEXTO_SECUNDARIO);
        subtitulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        encabezado.add(titulo);
        encabezado.add(Box.createVerticalStrut(TemaVisual.ESPACIO_SM));
        encabezado.add(subtitulo);

        add(encabezado, BorderLayout.NORTH);
    }

    private void configurarContenido() {
        JPanel contenido = new JPanel(new BorderLayout(0, TemaVisual.ESPACIO_MD));
        contenido.setOpaque(false);

        panelFormularios.setOpaque(false);

        panelFormularios.add(new FormularioGuiaTuristico(gestorEntidades), TipoEntidad.GUIA_TURISTICO.name());
        panelFormularios.add(new FormularioVehiculo(gestorEntidades), TipoEntidad.VEHICULO.name());

        panelFormularios.add(new FormularioColaboradorExterno(gestorEntidades), TipoEntidad.COLABORADOR_EXTERNO.name());

        contenido.add(crearSelectorEntidades(), BorderLayout.NORTH);
        contenido.add(panelFormularios, BorderLayout.CENTER);

        add(contenido, BorderLayout.CENTER);

        mostrarFormulario(TipoEntidad.VEHICULO);
    }

    private JButton crearBotonSelector(String texto, TipoEntidad tipo, IconoVectorial.Tipo tipoIcono) {
        JButton boton = new BotonRedondeado(texto);

        boton.setFont(TemaVisual.FUENTE_BOTON);
        boton.setBackground(TemaVisual.SUPERFICIE);
        boton.setForeground(TemaVisual.TEXTO_SECUNDARIO);
        boton.setIcon(new IconoVectorial(tipoIcono, 24));
        boton.setIconTextGap(TemaVisual.ESPACIO_SM);

        boton.setBorder(BorderFactory.createEmptyBorder(
                TemaVisual.ESPACIO_MD,
                TemaVisual.ESPACIO_SM,
                TemaVisual.ESPACIO_MD,
                TemaVisual.ESPACIO_SM
        ));

        boton.setPreferredSize(new Dimension(
                boton.getPreferredSize().width,
                64
        ));

        boton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        boton.addActionListener(evento -> mostrarFormulario(tipo));

        botones.put(tipo, boton);

        return boton;
    }

    private JPanel crearSelectorEntidades() {
        JPanel selector = new PanelRedondeado();
        selector.setLayout(new GridLayout(1, 3, TemaVisual.ESPACIO_SM, 0));

        selector.setBorder(BorderFactory.createEmptyBorder(
                TemaVisual.ESPACIO_SM,
                TemaVisual.ESPACIO_SM,
                TemaVisual.ESPACIO_SM,
                TemaVisual.ESPACIO_SM
        ));

        selector.add(crearBotonSelector("Guía turístico", TipoEntidad.GUIA_TURISTICO, IconoVectorial.Tipo.ENTIDADES));
        selector.add(crearBotonSelector("Vehículo", TipoEntidad.VEHICULO, IconoVectorial.Tipo.TRANSPORTE));

        selector.add(crearBotonSelector("Colaborador externo", TipoEntidad.COLABORADOR_EXTERNO, IconoVectorial.Tipo.COLABORADORES));

        return selector;
    }

    private void mostrarFormulario(TipoEntidad tipo) {
        cardLayout.show(panelFormularios, tipo.name());

        botones.forEach((tipoEntidad, boton) -> {
            boolean seleccionado = tipoEntidad == tipo;

            boton.setBackground(seleccionado ? TemaVisual.PRIMARIO : TemaVisual.SUPERFICIE);
            boton.setForeground(seleccionado ? TemaVisual.SUPERFICIE : TemaVisual.TEXTO_SECUNDARIO);
        });
    }
}
