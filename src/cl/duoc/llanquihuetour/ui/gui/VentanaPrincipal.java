package cl.duoc.llanquihuetour.ui.gui;

import cl.duoc.llanquihuetour.ui.gui.tema.TemaVisual;
import cl.duoc.llanquihuetour.ui.gui.componentes.MenuLateral;

import javax.swing.JFrame;
import java.awt.Dimension;
import java.io.Serial;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.BoxLayout;

public class VentanaPrincipal extends JFrame {
    @Serial
    private static final long serialVersionUID = 1L;

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel panelContenido = new JPanel(cardLayout);

    public VentanaPrincipal() {
        configurarVentana();
        configurarDistribucion();
        configurarVistas();
        mostrarVista("INICIO");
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

        MenuLateral menuLateral = new MenuLateral(this::mostrarVista);
        add(menuLateral, BorderLayout.WEST);
        add(panelContenido, BorderLayout.CENTER);
    }

    private void configurarVistas() {
        panelContenido.add(crearVistaProvisional("Inicio"), "INICIO");
        panelContenido.add(crearVistaProvisional("Registro"), "REGISTRO");
        panelContenido.add(crearVistaProvisional("Entidades"), "ENTIDADES");
        panelContenido.add(crearVistaProvisional("Indicadores"), "INDICADORES");
        panelContenido.add(crearVistaProvisional("Acerca de"), "ACERCA_DE");
    }

    private JPanel crearVistaProvisional(String titulo) {
        JPanel panel = new JPanel();

        JLabel etiquetaTitulo = new JLabel(titulo);
        etiquetaTitulo.setFont(TemaVisual.FUENTE_TITULO);

        panel.add(etiquetaTitulo);

        return panel;
    }

    private void mostrarVista(String nombreVista) {
        cardLayout.show(panelContenido, nombreVista);
    }

}
