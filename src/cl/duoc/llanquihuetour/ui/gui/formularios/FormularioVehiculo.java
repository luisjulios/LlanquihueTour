package cl.duoc.llanquihuetour.ui.gui.formularios;

import cl.duoc.llanquihuetour.data.GestorEntidades;
import cl.duoc.llanquihuetour.model.Vehiculo;
import cl.duoc.llanquihuetour.ui.gui.componentes.AccionesFormulario;
import cl.duoc.llanquihuetour.ui.gui.componentes.CampoFormulario;
import cl.duoc.llanquihuetour.ui.gui.componentes.IconoVectorial;
import cl.duoc.llanquihuetour.ui.gui.componentes.PanelRedondeado;
import cl.duoc.llanquihuetour.ui.gui.tema.TemaVisual;
import cl.duoc.llanquihuetour.utils.Validador;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JCheckBox;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.io.Serial;
import java.text.ParseException;
import java.util.Objects;

/**
 * Formulario gráfico para el registro de vehículos de transporte turístico.
 * <p>
 * Permite capturar los datos del vehículo, gestionar su disponibilidad
 * y registrar la entidad mediante un gestor compartido.
 * Delega las validaciones de negocio al modelo {@link Vehiculo}.
 * El contenido admite desplazamiento vertical para conservar la altura
 * de los campos en el tamaño mínimo de la ventana.
 */
public final class FormularioVehiculo extends PanelRedondeado {

    @Serial
    private static final long serialVersionUID = 1L;

    // Referencia de sesión: los componentes gráficos no se persisten mediante serialización.
    @SuppressWarnings("serial")
    private final GestorEntidades gestorEntidades;

    private final JTextField campoPatente = new JTextField();
    private final JTextField campoMarca = new JTextField();
    private final JTextField campoModelo = new JTextField();

    private final JSpinner campoCapacidad = new JSpinner(
            new SpinnerNumberModel(
                    Vehiculo.CAPACIDAD_MINIMA,
                    Vehiculo.CAPACIDAD_MINIMA,
                    Vehiculo.CAPACIDAD_MAXIMA,
                    1
            )
    );

    private final JFormattedTextField editorCapacidad =
            ((JSpinner.DefaultEditor) campoCapacidad.getEditor()).getTextField();

    private final JCheckBox campoDisponible = new JCheckBox("Vehículo disponible", true);

    /**
     * Construye e inicializa el formulario de registro de vehículos.
     *
     * @param gestorEntidades gestor compartido de entidades registradas
     * @throws NullPointerException si el gestor de entidades es nulo
     */
    public FormularioVehiculo(GestorEntidades gestorEntidades) {
        this.gestorEntidades = Objects.requireNonNull(gestorEntidades, "El gestor de entidades no puede ser nulo");

        configurarPanel();
        configurarCampos();
        configurarEncabezado();
        configurarContenido();
        configurarAcciones();
    }

    private void configurarPanel() {
        setLayout(new BorderLayout(0, TemaVisual.ESPACIO_LG));

        setBorder(BorderFactory.createEmptyBorder(
                TemaVisual.ESPACIO_LG,
                TemaVisual.ESPACIO_LG,
                TemaVisual.ESPACIO_LG,
                TemaVisual.ESPACIO_LG
        ));
    }

    /**
     * Configura el editor de capacidad para conservar las entradas
     * inválidas hasta que se realice la validación explícita del registro.
     */
    private void configurarCampos() {
        editorCapacidad.setFocusLostBehavior(JFormattedTextField.PERSIST);
    }

    private void configurarEncabezado() {
        JPanel encabezado = new JPanel(new BorderLayout(TemaVisual.ESPACIO_MD, 0));
        encabezado.setOpaque(false);

        JLabel icono = new JLabel(new IconoVectorial(IconoVectorial.Tipo.TRANSPORTE, 32));
        icono.setForeground(TemaVisual.PRIMARIO);

        JPanel textos = new JPanel();
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
        textos.setOpaque(false);

        JLabel titulo = new JLabel("Información del vehículo");
        titulo.setFont(TemaVisual.FUENTE_SUBTITULO);
        titulo.setForeground(TemaVisual.TEXTO);
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel descripcion = new JLabel("Completa los datos del recurso de transporte.");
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

    private void configurarContenido() {
        JPanel contenido = new JPanel();
        contenido.setLayout(new BoxLayout(contenido, BoxLayout.Y_AXIS));
        contenido.setOpaque(false);

        JPanel campos = crearPanelCampos();
        campos.setAlignmentX(Component.LEFT_ALIGNMENT);
        campos.setMaximumSize(new Dimension(Integer.MAX_VALUE, campos.getPreferredSize().height));

        campoDisponible.setFont(TemaVisual.FUENTE_CUERPO);
        campoDisponible.setForeground(TemaVisual.TEXTO);
        campoDisponible.setOpaque(false);
        campoDisponible.setAlignmentX(Component.LEFT_ALIGNMENT);

        contenido.add(campos);
        contenido.add(Box.createVerticalStrut(TemaVisual.ESPACIO_LG));
        contenido.add(campoDisponible);
        contenido.add(Box.createVerticalGlue());

        JPanel contenedor = new JPanel(new BorderLayout());
        contenedor.setOpaque(false);
        contenedor.setMinimumSize(new Dimension(0, 0));
        contenedor.add(contenido, BorderLayout.NORTH);

        JScrollPane desplazamiento = new JScrollPane(contenedor);
        desplazamiento.setBorder(BorderFactory.createEmptyBorder());
        desplazamiento.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        desplazamiento.getViewport().setBackground(TemaVisual.SUPERFICIE);
        desplazamiento.getVerticalScrollBar().setUnitIncrement(TemaVisual.ESPACIO_MD);
        add(desplazamiento, BorderLayout.CENTER);
    }

    private void configurarAcciones() {
        JPanel acciones = new JPanel(new BorderLayout(0, TemaVisual.ESPACIO_MD));
        acciones.setOpaque(false);

        JSeparator separador = new JSeparator();
        separador.setForeground(TemaVisual.BORDE);

        AccionesFormulario botones = new AccionesFormulario(
                "Registrar vehículo",
                this::limpiarFormulario,
                this::registrarVehiculo
        );

        acciones.add(separador, BorderLayout.NORTH);
        acciones.add(botones, BorderLayout.CENTER);

        add(acciones, BorderLayout.SOUTH);
    }

    private JPanel crearPanelCampos() {
        JPanel campos = new JPanel(new GridLayout(2, 2, TemaVisual.ESPACIO_LG, TemaVisual.ESPACIO_LG));
        campos.setOpaque(false);

        campos.add(new CampoFormulario("Patente", campoPatente, Vehiculo.LONGITUD_MAXIMA_PATENTE, Vehiculo.PATRON_CARACTERES_PATENTE));
        campos.add(new CampoFormulario("Marca", campoMarca, Validador.LONGITUD_MAXIMA_TEXTO));
        campos.add(new CampoFormulario("Modelo", campoModelo, Validador.LONGITUD_MAXIMA_TEXTO));
        campos.add(new CampoFormulario("Capacidad de pasajeros", campoCapacidad));

        return campos;
    }

    private void registrarVehiculo() {
        try {
            // El formato del spinner puede aceptar parcialmente decimales o texto adicional.
            int capacidad = Integer.parseInt(editorCapacidad.getText().strip());
            campoCapacidad.commitEdit();

            Vehiculo vehiculo = new Vehiculo(
                    campoPatente.getText().strip(),
                    campoMarca.getText().strip(),
                    campoModelo.getText().strip(),
                    capacidad,
                    campoDisponible.isSelected()
            );

            gestorEntidades.agregarEntidad(vehiculo);

        } catch (ParseException | NumberFormatException excepcion) {
            JOptionPane.showMessageDialog(
                    this,
                    "La capacidad de pasajeros debe ser un número entero entre "
                            + Vehiculo.CAPACIDAD_MINIMA + " y "
                            + Vehiculo.CAPACIDAD_MAXIMA + ".",
                    "Datos incorrectos",
                    JOptionPane.WARNING_MESSAGE
            );

            editorCapacidad.requestFocusInWindow();
            editorCapacidad.selectAll();
            return;
        } catch (IllegalArgumentException excepcion) {
            JOptionPane.showMessageDialog(
                    this,
                    excepcion.getMessage(),
                    "Datos incorrectos",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        JOptionPane.showMessageDialog(
                this,
                "El vehículo se ha registrado correctamente.",
                "Registro exitoso",
                JOptionPane.INFORMATION_MESSAGE
        );

        limpiarFormulario();
    }

    private void limpiarFormulario() {
        campoPatente.setText("");
        campoMarca.setText("");
        campoModelo.setText("");

        campoCapacidad.setValue(Vehiculo.CAPACIDAD_MINIMA);
        editorCapacidad.setValue(Vehiculo.CAPACIDAD_MINIMA);
        editorCapacidad.setText(String.valueOf(Vehiculo.CAPACIDAD_MINIMA));

        campoDisponible.setSelected(true);

        campoPatente.requestFocusInWindow();
    }

}
