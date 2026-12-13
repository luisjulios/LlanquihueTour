package cl.duoc.llanquihuetour.ui.gui.componentes;

import cl.duoc.llanquihuetour.ui.gui.tema.TemaVisual;

import javax.swing.JPanel;
import javax.swing.BoxLayout;
import javax.swing.BorderFactory;
import java.awt.Dimension;
import java.io.Serial;
import javax.swing.JLabel;
import javax.swing.Box;
import javax.swing.JSeparator;
import java.awt.Component;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import java.util.function.Consumer;
import java.awt.Cursor;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Panel de navegación lateral de la aplicación.
 * Organiza las opciones de navegación, administra su estado visual
 * y comunica los cambios de vista mediante una función de callback.
 */
public class MenuLateral extends JPanel {

    @Serial
    private static final long serialVersionUID = 1L;
    private final Consumer<String> alNavegar;
    private JButton botonSeleccionado;


    /**
     * Crea el menú lateral y configura sus componentes visuales.
     *
     * @param alNavegar función que recibe el identificador de la vista seleccionada
     */
    public MenuLateral(Consumer<String> alNavegar) {
        this.alNavegar = alNavegar;

        configurarPanel();
        configurarEncabezado();
        configurarBotones();
        configurarPie();
    }

    private void configurarPanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(TemaVisual.SECUNDARIO);
        setPreferredSize(new Dimension(TemaVisual.ANCHO_MENU_LATERAL, 0));

        setBorder(BorderFactory.createEmptyBorder(TemaVisual.ESPACIO_LG, TemaVisual.ESPACIO_MD, TemaVisual.ESPACIO_LG, TemaVisual.ESPACIO_MD));
    }

    private void configurarEncabezado() {
        JLabel titulo = new JLabel("LlanquihueTour");
        titulo.setFont(TemaVisual.FUENTE_SUBTITULO);
        titulo.setForeground(TemaVisual.SUPERFICIE);
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitulo = new JLabel("Gestión de recursos turísticos");
        subtitulo.setFont(TemaVisual.FUENTE_AUXILIAR);
        subtitulo.setForeground(TemaVisual.PRIMARIO_CLARO);
        subtitulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JSeparator separador = new JSeparator();
        separador.setForeground(TemaVisual.TEXTO_SECUNDARIO);
        separador.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        separador.setAlignmentX(Component.LEFT_ALIGNMENT);

        add(titulo);
        add(Box.createVerticalStrut(TemaVisual.ESPACIO_XS));
        add(subtitulo);
        add(Box.createVerticalStrut(TemaVisual.ESPACIO_LG));
        add(separador);
        add(Box.createVerticalStrut(TemaVisual.ESPACIO_LG));
    }

    /**
     * Crea un botón de navegación con icono, estilo personalizado
     * y eventos de interacción.
     *
     * @param texto       texto visible del botón
     * @param nombreVista identificador de la vista asociada
     * @param tipoIcono   tipo de icono que acompaña al texto
     * @return botón de navegación configurado
     */
    private JButton crearBoton(String texto, String nombreVista, IconoMenu.Tipo tipoIcono) {
        JButton boton = new BotonRedondeado(texto);

        boton.setIcon(new IconoMenu(tipoIcono, TemaVisual.TAMANIO_ICONO));
        boton.setIconTextGap(TemaVisual.ESPACIO_SM);

        boton.setFont(TemaVisual.FUENTE_BOTON);
        boton.setForeground(TemaVisual.SUPERFICIE);
        boton.setBackground(TemaVisual.SECUNDARIO);

        boton.setHorizontalAlignment(SwingConstants.LEFT);
        boton.setAlignmentX(Component.LEFT_ALIGNMENT);

        boton.setBorder(BorderFactory.createEmptyBorder(0, TemaVisual.ESPACIO_MD, 0, TemaVisual.ESPACIO_MD));

        boton.setMaximumSize(new Dimension(Integer.MAX_VALUE, TemaVisual.ALTO_BOTON));
        boton.setPreferredSize(new Dimension(0, TemaVisual.ALTO_BOTON));

        boton.addActionListener(evento -> {
            alNavegar.accept(nombreVista);
            seleccionarBoton(boton);
        });
        boton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        boton.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent evento) {
                if (boton != botonSeleccionado) {
                    boton.setBackground(TemaVisual.SECUNDARIO_HOVER);
                }
            }

            @Override
            public void mouseExited(MouseEvent evento) {
                if (boton != botonSeleccionado) {
                    boton.setBackground(TemaVisual.SECUNDARIO);
                }
            }
        });

        return boton;
    }

    /**
     * Actualiza el estado visual del menú, restaurando el color
     * del botón anterior y resaltando el nuevo botón seleccionado.
     *
     * @param boton botón que se establecerá como seleccionado
     */
    private void seleccionarBoton(JButton boton) {
        if (botonSeleccionado != null) {
            botonSeleccionado.setBackground(TemaVisual.SECUNDARIO);
        }

        botonSeleccionado = boton;
        botonSeleccionado.setBackground(TemaVisual.PRIMARIO);
    }

    private void configurarBotones() {
        JButton botonInicio = crearBoton("Inicio", "INICIO", IconoMenu.Tipo.INICIO);

        add(botonInicio);
        seleccionarBoton(botonInicio);

        add(Box.createVerticalStrut(TemaVisual.ESPACIO_SM));
        add(crearBoton("Registrar", "REGISTRO", IconoMenu.Tipo.REGISTRO));

        add(Box.createVerticalStrut(TemaVisual.ESPACIO_SM));
        add(crearBoton("Entidades", "ENTIDADES", IconoMenu.Tipo.ENTIDADES));

        add(Box.createVerticalStrut(TemaVisual.ESPACIO_SM));
        add(crearBoton("Indicadores", "INDICADORES", IconoMenu.Tipo.INDICADORES));

        add(Box.createVerticalStrut(TemaVisual.ESPACIO_SM));
        add(crearBoton("Acerca de", "ACERCA_DE", IconoMenu.Tipo.ACERCA_DE));
    }

    private void configurarPie() {
        JLabel nombreAplicacion = new JLabel("LlanquihueTour");
        nombreAplicacion.setFont(TemaVisual.FUENTE_AUXILIAR);
        nombreAplicacion.setForeground(TemaVisual.SUPERFICIE);
        nombreAplicacion.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel descripcion = new JLabel("Sistema de gestión turística");
        descripcion.setFont(TemaVisual.FUENTE_AUXILIAR);
        descripcion.setForeground(TemaVisual.PRIMARIO_CLARO);
        descripcion.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel copyright = new JLabel("© 2026");
        copyright.setFont(TemaVisual.FUENTE_AUXILIAR);
        copyright.setForeground(TemaVisual.PRIMARIO_CLARO);
        copyright.setAlignmentX(Component.LEFT_ALIGNMENT);

        add(Box.createVerticalGlue());
        add(Box.createVerticalStrut(TemaVisual.ESPACIO_MD));
        add(nombreAplicacion);
        add(Box.createVerticalStrut(TemaVisual.ESPACIO_XS));
        add(descripcion);
        add(Box.createVerticalStrut(TemaVisual.ESPACIO_XS));
        add(copyright);
    }
}
