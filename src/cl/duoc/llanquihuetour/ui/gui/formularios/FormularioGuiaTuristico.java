package cl.duoc.llanquihuetour.ui.gui.formularios;

import cl.duoc.llanquihuetour.data.GestorEntidades;
import cl.duoc.llanquihuetour.model.Persona;
import cl.duoc.llanquihuetour.model.Direccion;
import cl.duoc.llanquihuetour.model.Empleado;
import cl.duoc.llanquihuetour.model.GuiaTuristico;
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
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.io.Serial;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/**
 * Captura los datos del guía turístico y registra la entidad en el gestor compartido.
 * Delega las reglas de negocio al modelo {@link GuiaTuristico} y conserva
 * las entradas cuando la conversión o validación falla.
 * El contenido se desplaza verticalmente con encabezado y acciones fijos.
 */
public final class FormularioGuiaTuristico extends PanelRedondeado {

    @Serial
    private static final long serialVersionUID = 1L;

    // Este componente gráfico no se serializa.
    @SuppressWarnings("serial")
    private final GestorEntidades gestorEntidades;

    private final JTextField campoNombreCompleto = new JTextField();
    private final JTextField campoEmail = new JTextField();
    private final JTextField campoTelefono = new JTextField();
    private final FormularioDireccion formularioDireccion = new FormularioDireccion();
    private final JTextField campoEspecialidad = new JTextField();
    private final JTextField campoFechaIngreso = new JTextField();
    private final JTextField campoIdiomas = new JTextField();
    private final JTextField campoAniosExperiencia = new JTextField("0");
    private final JCheckBox campoActivo = new JCheckBox("Guía activo", true);

    /**
     * Construye el formulario con el gestor compartido de la aplicación.
     *
     * @param gestorEntidades gestor que recibe las entidades registradas
     * @throws NullPointerException si el gestor es nulo
     */
    public FormularioGuiaTuristico(GestorEntidades gestorEntidades) {
        this.gestorEntidades = Objects.requireNonNull(gestorEntidades, "El gestor de entidades no puede ser nulo");

        configurarPanel();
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

    private void configurarEncabezado() {
        JPanel encabezado = new JPanel(new BorderLayout(TemaVisual.ESPACIO_MD, 0));
        encabezado.setOpaque(false);

        JLabel icono = new JLabel(new IconoVectorial(IconoVectorial.Tipo.ENTIDADES, 32));
        icono.setForeground(TemaVisual.PRIMARIO);

        JPanel textos = new JPanel();
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
        textos.setOpaque(false);

        JLabel titulo = new JLabel("Información del guía turístico");
        titulo.setFont(TemaVisual.FUENTE_SUBTITULO);
        titulo.setForeground(TemaVisual.TEXTO);
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel descripcion = new JLabel("Completa los datos personales y profesionales.");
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

        contenido.add(crearSeccion("Información personal", crearCamposPersonales()));
        contenido.add(Box.createVerticalStrut(TemaVisual.ESPACIO_LG));
        contenido.add(crearSeccion("Dirección", formularioDireccion));
        contenido.add(Box.createVerticalStrut(TemaVisual.ESPACIO_LG));
        contenido.add(crearSeccion("Información profesional", crearCamposProfesionales()));
        contenido.add(Box.createVerticalStrut(TemaVisual.ESPACIO_LG));

        campoActivo.setFont(TemaVisual.FUENTE_CUERPO);
        campoActivo.setForeground(TemaVisual.TEXTO);
        campoActivo.setOpaque(false);
        campoActivo.setAlignmentX(Component.LEFT_ALIGNMENT);
        contenido.add(campoActivo);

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
        add(desplazamiento, BorderLayout.CENTER);
    }

    private void configurarAcciones() {
        JPanel acciones = new JPanel(new BorderLayout(0, TemaVisual.ESPACIO_MD));
        acciones.setOpaque(false);

        JSeparator separador = new JSeparator();
        separador.setForeground(TemaVisual.BORDE);
        acciones.add(separador, BorderLayout.NORTH);
        acciones.add(new AccionesFormulario(
                "Registrar guía turístico",
                this::limpiarFormulario,
                this::registrarGuiaTuristico
        ), BorderLayout.CENTER);
        add(acciones, BorderLayout.SOUTH);
    }

    private JPanel crearSeccion(String texto, JPanel campos) {
        JPanel seccion = new JPanel(new BorderLayout(0, TemaVisual.ESPACIO_MD));
        seccion.setOpaque(false);
        seccion.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel titulo = new JLabel(texto);
        titulo.setFont(TemaVisual.FUENTE_BOTON);
        titulo.setForeground(TemaVisual.TEXTO);
        seccion.add(titulo, BorderLayout.NORTH);
        seccion.add(campos, BorderLayout.CENTER);
        seccion.setMaximumSize(new Dimension(Integer.MAX_VALUE, seccion.getPreferredSize().height));
        return seccion;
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
        campos.add(new CampoFormulario("Fecha de ingreso (AAAA-MM-DD)", campoFechaIngreso));
        campos.add(new CampoFormulario("Especialidad", campoEspecialidad, Validador.LONGITUD_MAXIMA_TEXTO));
        campos.add(new CampoFormulario("Idiomas (separados por comas)", campoIdiomas, Validador.LONGITUD_MAXIMA_TEXTO));
        campos.add(new CampoFormulario("Años de experiencia (entero)", campoAniosExperiencia));
        return campos;
    }

    private void registrarGuiaTuristico() {
        JComponent campoActual = campoNombreCompleto;
        try {
            String nombre = Validador.validarTexto(campoNombreCompleto.getText().strip(), "nombre completo", Validador.LONGITUD_MAXIMA_TEXTO);
            campoActual = campoEmail;
            String email = Persona.validarEmail(campoEmail.getText().strip());
            campoActual = campoTelefono;
            String telefono = Validador.validarDigitos(campoTelefono.getText().strip(), "teléfono", Persona.LONGITUD_MAXIMA_TELEFONO);
            campoActual = formularioDireccion;
            Direccion direccion = formularioDireccion.obtenerDireccion();
            campoActual = campoFechaIngreso;
            LocalDate fechaIngreso = Empleado.validarFechaIngreso(LocalDate.parse(campoFechaIngreso.getText().strip()));
            campoActual = campoEspecialidad;
            String especialidad = Validador.validarTexto(campoEspecialidad.getText().strip(), "especialidad", Validador.LONGITUD_MAXIMA_TEXTO);
            campoActual = campoIdiomas;
            List<String> idiomas = GuiaTuristico.validarIdiomas(Arrays.stream(campoIdiomas.getText().split(",", -1))
                    .map(String::strip)
                    .toList());
            campoActual = campoAniosExperiencia;
            int aniosExperiencia = Integer.parseInt(campoAniosExperiencia.getText().strip());
            GuiaTuristico entidad = new GuiaTuristico(nombre, email, telefono, direccion,
                    fechaIngreso, campoActivo.isSelected(), especialidad, idiomas, aniosExperiencia);
            gestorEntidades.agregarEntidad(entidad);
        } catch (DateTimeParseException excepcion) {
            CampoFormulario.mostrarError(campoActual, "La fecha de ingreso debe ser una fecha válida con formato AAAA-MM-DD.");
            return;
        } catch (NumberFormatException excepcion) {
            CampoFormulario.mostrarError(campoActual, "Los años de experiencia deben ser un número entero válido.");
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
                "El guía turístico se ha registrado correctamente.",
                "Registro exitoso",
                JOptionPane.INFORMATION_MESSAGE
        );
        limpiarFormulario();
    }

    private void limpiarFormulario() {
        campoNombreCompleto.setText("");
        campoEmail.setText("");
        campoTelefono.setText("");
        formularioDireccion.limpiarFormulario();
        campoEspecialidad.setText("");
        campoFechaIngreso.setText("");
        campoIdiomas.setText("");
        campoAniosExperiencia.setText("0");
        campoActivo.setSelected(true);
        campoNombreCompleto.requestFocusInWindow();
    }
}
