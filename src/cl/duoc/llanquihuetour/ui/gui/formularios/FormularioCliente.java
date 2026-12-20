package cl.duoc.llanquihuetour.ui.gui.formularios;

import cl.duoc.llanquihuetour.data.GestorEntidades;
import cl.duoc.llanquihuetour.model.Cliente;
import cl.duoc.llanquihuetour.model.Persona;
import cl.duoc.llanquihuetour.model.Direccion;
import cl.duoc.llanquihuetour.ui.gui.componentes.CampoFormulario;
import cl.duoc.llanquihuetour.ui.gui.componentes.IconoVectorial;
import cl.duoc.llanquihuetour.ui.gui.tema.TemaVisual;
import cl.duoc.llanquihuetour.utils.Validador;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.io.Serial;

/**
 * Captura los datos personales y de contacto del cliente
 * y registra la entidad en el gestor compartido.
 * Delega las validaciones al modelo y conserva los datos
 * ingresados cuando ocurre un error.
 */
public final class FormularioCliente extends FormularioEntidad {

    @Serial
    private static final long serialVersionUID = 1L;

    private final JTextField campoNombreCompleto = new JTextField();
    private final JTextField campoEmail = new JTextField();
    private final JTextField campoTelefono = new JTextField();
    private final FormularioDireccion formularioDireccion = new FormularioDireccion();

    /**
     * Construye el formulario con el gestor compartido de la aplicación.
     *
     * @param gestorEntidades gestor que recibe las entidades registradas
     * @throws NullPointerException si el gestor es nulo
     */
    public FormularioCliente(GestorEntidades gestorEntidades) {
        super(gestorEntidades);
        construir("Información del cliente", "Completa los datos personales y de contacto.",
                IconoVectorial.Tipo.CLIENTES, "Registrar cliente");
    }

    @Override
    protected JComponent crearContenido() {
        JPanel contenido = new JPanel();
        contenido.setLayout(new BoxLayout(contenido, BoxLayout.Y_AXIS));
        contenido.setOpaque(false);

        contenido.add(crearSeccion("Información personal", crearCamposPersonales()));
        contenido.add(Box.createVerticalStrut(TemaVisual.ESPACIO_LG));
        contenido.add(crearSeccion("Dirección", formularioDireccion));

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

    private JPanel crearCamposPersonales() {
        JPanel campos = new JPanel(new GridLayout(0, 2, TemaVisual.ESPACIO_LG, TemaVisual.ESPACIO_LG));
        campos.setOpaque(false);

        campos.add(new CampoFormulario("Nombre completo", campoNombreCompleto, Validador.LONGITUD_MAXIMA_TEXTO));
        campos.add(new CampoFormulario("Correo electrónico", campoEmail, Validador.LONGITUD_MAXIMA_TEXTO));
        campos.add(new CampoFormulario("Teléfono", campoTelefono, Persona.LONGITUD_MAXIMA_TELEFONO, Validador.PATRON_DIGITOS));

        return campos;
    }

    @Override
    protected void registrar() {
        JComponent campoActual = campoNombreCompleto;

        try {
            String nombre = Validador.validarTexto(campoNombreCompleto.getText().strip(), "nombre completo", Validador.LONGITUD_MAXIMA_TEXTO);

            campoActual = campoEmail;
            String email = Persona.validarEmail(campoEmail.getText().strip());

            campoActual = campoTelefono;
            String telefono = Validador.validarDigitos(campoTelefono.getText().strip(), "teléfono", Persona.LONGITUD_MAXIMA_TELEFONO);

            campoActual = formularioDireccion;
            Direccion direccion = formularioDireccion.obtenerDireccion();

            Cliente entidad = new Cliente(nombre, email, telefono, direccion);
            gestorEntidades.agregarEntidad(entidad);

        } catch (IllegalArgumentException excepcion) {
            if (campoActual == formularioDireccion) {
                campoActual = formularioDireccion.obtenerCampoInvalido();
            }

            CampoFormulario.mostrarError(campoActual, excepcion.getMessage());
            return;
        }

        JOptionPane.showMessageDialog(
                this,
                "El cliente se ha registrado correctamente.",
                "Registro exitoso",
                JOptionPane.INFORMATION_MESSAGE
        );

        limpiarFormulario();
    }

    @Override
    protected void limpiarFormulario() {
        campoNombreCompleto.setText("");
        campoEmail.setText("");
        campoTelefono.setText("");
        formularioDireccion.limpiarFormulario();
        campoNombreCompleto.requestFocusInWindow();
    }
}