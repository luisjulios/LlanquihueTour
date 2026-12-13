package cl.duoc.llanquihuetour.ui.gui;

import cl.duoc.llanquihuetour.ui.gui.tema.TemaVisual;
import cl.duoc.llanquihuetour.ui.gui.componentes.MenuLateral;
import cl.duoc.llanquihuetour.ui.gui.vistas.PanelInicio;
import cl.duoc.llanquihuetour.data.GestorEntidades;
import cl.duoc.llanquihuetour.ui.gui.navegacion.Vista;
import cl.duoc.llanquihuetour.ui.gui.vistas.PanelRegistro;

import javax.swing.JFrame;
import java.awt.Dimension;
import java.io.Serial;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.CardLayout;

public final class VentanaPrincipal extends JFrame {
    @Serial
    private static final long serialVersionUID = 1L;

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel panelContenido = new JPanel(cardLayout);
    // Referencia de sesión: los componentes gráficos no se persisten mediante serialización.
    @SuppressWarnings("serial")
    private final GestorEntidades gestorEntidades = new GestorEntidades();
    private final PanelInicio panelInicio = new PanelInicio(gestorEntidades, this::mostrarVista);
    private final MenuLateral menuLateral = new MenuLateral(this::mostrarVista);

    public VentanaPrincipal() {
        configurarVentana();
        configurarDistribucion();
        configurarVistas();
        mostrarVista(Vista.INICIO);
    }

    private void configurarVentana() {
        setTitle("LlanquihueTour");
        setSize(TemaVisual.ANCHO_VENTANA, TemaVisual.ALTO_VENTANA);
        setMinimumSize(new Dimension(TemaVisual.ANCHO_MINIMO_VENTANA, TemaVisual.ALTO_MINIMO_VENTANA));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);
    }

    private void configurarDistribucion() {
        setLayout(new BorderLayout());

        add(menuLateral, BorderLayout.WEST);
        add(panelContenido, BorderLayout.CENTER);
    }

    private void configurarVistas() {
        panelContenido.add(panelInicio, Vista.INICIO.name());
        panelContenido.add(new PanelRegistro(gestorEntidades), Vista.REGISTRO.name());
    }

    private void mostrarVista(Vista vista) {
        if (vista == Vista.INICIO) {
            panelInicio.actualizarContenido();
        }

        cardLayout.show(panelContenido, vista.name());
        menuLateral.seleccionarVista(vista);
    }

}
