package cl.duoc.llanquihuetour.ui.gui.formularios;

import cl.duoc.llanquihuetour.data.GestorEntidades;
import cl.duoc.llanquihuetour.model.Persona;
import cl.duoc.llanquihuetour.model.Direccion;
import cl.duoc.llanquihuetour.model.ColaboradorExterno;
import cl.duoc.llanquihuetour.ui.gui.componentes.CampoFormulario;
import cl.duoc.llanquihuetour.ui.gui.componentes.IconoVectorial;
import cl.duoc.llanquihuetour.ui.gui.tema.TemaVisual;
import cl.duoc.llanquihuetour.utils.Validador;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JCheckBox;
import javax.swing.JComponent;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.io.Serial;

/**
 * Captura los datos del colaborador externo y registra la entidad en el gestor compartido.
 * Delega las reglas de negocio al modelo {@link ColaboradorExterno} y conserva
 * las entradas cuando la conversión o validación falla.
 * El contenido se desplaza verticalmente con encabezado y acciones fijos.
 */
public final class FormularioColaboradorExterno extends FormularioEntidad {

    @Serial
    private static final long serialVersionUID = 1L;

    private final JTextField campoNombreCompleto = new JTextField();
    private final JTextField campoEmail = new JTextField();
    private final JTextField campoTelefono = new JTextField();
    private final FormularioDireccion formularioDireccion = new FormularioDireccion();
    private final JTextField campoEspecialidad = new JTextField();
    private final JTextField campoEmpresa = new JTextField();
    private final JTextField campoTarifa = new JTextField();
    private final JCheckBox campoDisponible = new JCheckBox("Colaborador disponible", true);

    /**
     * Construye el formulario con el gestor compartido de la aplicación.
     *
     * @param gestorEntidades gestor que recibe las entidades registradas
     * @throws NullPointerException si el gestor es nulo
     */
    public FormularioColaboradorExterno(GestorEntidades gestorEntidades) {
        super(gestorEntidades);
        construir("Información del colaborador externo", "Completa los datos personales y profesionales.",
                IconoVectorial.Tipo.COLABORADORES, "Registrar colaborador");
    }

    @Override
    protected JComponent crearContenido() {
        JPanel contenido = new JPanel();
        contenido.setLayout(new BoxLayout(contenido, BoxLayout.Y_AXIS));
        contenido.setOpaque(false);

        contenido.add(crearSeccion("Información personal", crearCamposPersonales()));
        contenido.add(Box.createVerticalStrut(TemaVisual.ESPACIO_LG));
        contenido.add(crearSeccion("Dirección", formularioDireccion));
        contenido.add(Box.createVerticalStrut(TemaVisual.ESPACIO_LG));
        contenido.add(crearSeccion("Información profesional", crearCamposProfesionales()));
        contenido.add(Box.createVerticalStrut(TemaVisual.ESPACIO_LG));

        campoDisponible.setFont(TemaVisual.FUENTE_CUERPO);
        campoDisponible.setForeground(TemaVisual.TEXTO);
        campoDisponible.setOpaque(false);
        campoDisponible.setAlignmentX(Component.LEFT_ALIGNMENT);
        contenido.add(campoDisponible);

        // El contenedor toma el ancho del viewport y conserva la altura de los campos.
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

    private JPanel crearCamposProfesionales() {
        JPanel campos = new JPanel(new GridLayout(0, 2, TemaVisual.ESPACIO_LG, TemaVisual.ESPACIO_LG));
        campos.setOpaque(false);
        campos.add(new CampoFormulario("Especialidad", campoEspecialidad, Validador.LONGITUD_MAXIMA_TEXTO));
        campos.add(new CampoFormulario("Empresa", campoEmpresa, Validador.LONGITUD_MAXIMA_TEXTO));
        campos.add(new CampoFormulario("Tarifa por servicio (CLP, entero)", campoTarifa));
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
            campoActual = campoEspecialidad;
            String especialidad = Validador.validarTexto(campoEspecialidad.getText().strip(), "especialidad", Validador.LONGITUD_MAXIMA_TEXTO);
            campoActual = campoEmpresa;
            String empresa = Validador.validarTexto(campoEmpresa.getText().strip(), "empresa", Validador.LONGITUD_MAXIMA_TEXTO);
            campoActual = campoTarifa;
            int tarifa = Integer.parseInt(campoTarifa.getText().strip());
            ColaboradorExterno entidad = new ColaboradorExterno(nombre, email, telefono, direccion,
                    especialidad, empresa, tarifa, campoDisponible.isSelected());
            gestorEntidades.agregarEntidad(entidad);
        } catch (NumberFormatException excepcion) {
            CampoFormulario.mostrarError(campoActual, "La tarifa por servicio debe ser un número entero de pesos chilenos (CLP).");
            return;
        } catch (IllegalArgumentException excepcion) {
            if (campoActual == formularioDireccion) {
                campoActual = formularioDireccion.obtenerCampoInvalido();
            }
            CampoFormulario.mostrarError(campoActual, excepcion.getMessage());
            return;
        }

        JOptionPane.showMessageDialog(
                this,
                "El colaborador externo se ha registrado correctamente.",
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
        campoEspecialidad.setText("");
        campoEmpresa.setText("");
        campoTarifa.setText("");
        campoDisponible.setSelected(true);
        campoNombreCompleto.requestFocusInWindow();
    }
}
