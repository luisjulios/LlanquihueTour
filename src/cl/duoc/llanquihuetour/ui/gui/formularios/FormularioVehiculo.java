package cl.duoc.llanquihuetour.ui.gui.formularios;

import cl.duoc.llanquihuetour.data.GestorEntidades;
import cl.duoc.llanquihuetour.model.Vehiculo;
import cl.duoc.llanquihuetour.ui.gui.componentes.CampoFormulario;
import cl.duoc.llanquihuetour.ui.gui.componentes.IconoVectorial;
import cl.duoc.llanquihuetour.ui.gui.tema.TemaVisual;
import cl.duoc.llanquihuetour.utils.Validador;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JCheckBox;
import javax.swing.JComponent;
import javax.swing.JFormattedTextField;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.io.Serial;
import java.text.ParseException;

/**
 * Formulario gráfico para el registro de vehículos de transporte turístico.
 * <p>
 * Permite capturar los datos del vehículo, gestionar su disponibilidad
 * y registrar la entidad mediante un gestor compartido.
 * Delega las validaciones de negocio al modelo {@link Vehiculo}.
 * El contenido admite desplazamiento vertical para conservar la altura
 * de los campos en el tamaño mínimo de la ventana.
 */
public final class FormularioVehiculo extends FormularioEntidad {

    @Serial
    private static final long serialVersionUID = 1L;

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
        super(gestorEntidades);
        configurarCampos();
        construir("Información del vehículo", "Completa los datos del recurso de transporte.",
                IconoVectorial.Tipo.TRANSPORTE, "Registrar vehículo");
    }

    /**
     * Configura el editor de capacidad para conservar las entradas
     * inválidas hasta que se realice la validación explícita del registro.
     */
    private void configurarCampos() {
        editorCapacidad.setFocusLostBehavior(JFormattedTextField.PERSIST);
    }

    @Override
    protected JComponent crearContenido() {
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
        return desplazamiento;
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

    @Override
    protected void registrar() {
        JTextField campoActual = campoPatente;
        try {
            String patente = Vehiculo.validarPatente(campoPatente.getText().strip());
            campoActual = campoMarca;
            String marca = Validador.validarTexto(campoMarca.getText().strip(), "marca", Validador.LONGITUD_MAXIMA_TEXTO);
            campoActual = campoModelo;
            String modelo = Validador.validarTexto(campoModelo.getText().strip(), "modelo", Validador.LONGITUD_MAXIMA_TEXTO);
            campoActual = editorCapacidad;
            // El formato del spinner puede aceptar parcialmente decimales o texto adicional.
            int capacidad = Integer.parseInt(editorCapacidad.getText().strip());
            Vehiculo vehiculo = new Vehiculo(patente, marca, modelo, capacidad, campoDisponible.isSelected());
            campoCapacidad.commitEdit();
            gestorEntidades.agregarEntidad(vehiculo);
        } catch (ParseException | NumberFormatException excepcion) {
            CampoFormulario.mostrarError(campoActual,
                    "La capacidad de pasajeros debe ser un número entero entre "
                            + Vehiculo.CAPACIDAD_MINIMA + " y "
                            + Vehiculo.CAPACIDAD_MAXIMA + ".");
            return;
        } catch (IllegalArgumentException excepcion) {
            CampoFormulario.mostrarError(campoActual, excepcion.getMessage());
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

    @Override
    protected void limpiarFormulario() {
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
