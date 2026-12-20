package cl.duoc.llanquihuetour.ui.gui.formularios;

import cl.duoc.llanquihuetour.data.GestorEntidades;
import cl.duoc.llanquihuetour.model.Cliente;
import cl.duoc.llanquihuetour.model.Reserva;
import cl.duoc.llanquihuetour.model.ServicioTuristico;
import cl.duoc.llanquihuetour.ui.gui.componentes.CampoFormulario;
import cl.duoc.llanquihuetour.ui.gui.componentes.IconoVectorial;
import cl.duoc.llanquihuetour.ui.gui.tema.TemaVisual;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.io.Serial;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Locale;

/**
 * Formulario gráfico para el registro de reservas de servicios turísticos.
 * <p>
 * Permite seleccionar un cliente registrado, un servicio turístico,
 * una fecha y una cantidad de participantes.
 * Presenta una estimación automática del importe total y delega
 * las validaciones de negocio al modelo {@link Reserva}.
 */
public final class FormularioReserva extends FormularioEntidad {

    @Serial
    private static final long serialVersionUID = 1L;

    private final JComboBox<Cliente> campoCliente = new JComboBox<>();
    private final JComboBox<ServicioTuristico> campoServicio = new JComboBox<>();
    private final JTextField campoFechaReserva = new JTextField();

    private final JSpinner campoParticipantes = new JSpinner(
            new SpinnerNumberModel(1, 1, Integer.MAX_VALUE, 1)
    );

    private final JFormattedTextField editorParticipantes =
            ((JSpinner.DefaultEditor) campoParticipantes.getEditor()).getTextField();

    private final JLabel etiquetaPrecio = new JLabel("$0 CLP");
    private final JLabel etiquetaTotal = new JLabel("$0 CLP");

    /**
     * Construye el formulario utilizando el gestor compartido
     * y el catálogo de servicios turísticos disponibles.
     *
     * @param gestorEntidades gestor compartido de entidades registradas
     * @param servicios       catálogo de servicios turísticos disponibles
     * @throws NullPointerException si alguna dependencia es nula
     */
    public FormularioReserva(GestorEntidades gestorEntidades, List<ServicioTuristico> servicios) {
        super(gestorEntidades);

        configurarCampos(servicios);
        configurarRenderers();
        configurarEventos();
        actualizarClientes();

        construir("Información de la reserva", "Selecciona el cliente y el servicio turístico.",
                IconoVectorial.Tipo.RESERVAS, "Registrar reserva");

        actualizarTotal();
    }

    private void configurarCampos(List<ServicioTuristico> servicios) {
        editorParticipantes.setFocusLostBehavior(JFormattedTextField.PERSIST);

        JSpinner.NumberEditor editor = (JSpinner.NumberEditor) campoParticipantes.getEditor();
        editor.getFormat().setGroupingUsed(false);

        for (ServicioTuristico servicio : servicios) {
            campoServicio.addItem(servicio);
        }

        campoServicio.setSelectedIndex(-1);
        campoFechaReserva.setText(LocalDate.now().toString());
    }

    private void configurarRenderers() {
        campoCliente.setRenderer(new DefaultListCellRenderer() {

            @Serial
            private static final long serialVersionUID = 1L;

            @Override
            public Component getListCellRendererComponent(
                    JList<?> lista, Object valor, int indice,
                    boolean seleccionado, boolean tieneFoco) {

                super.getListCellRendererComponent(lista, valor, indice, seleccionado, tieneFoco);

                if (valor instanceof Cliente cliente) {
                    setText(cliente.getNombreCompleto() + " — " + cliente.getEmail());
                } else if (campoCliente.getItemCount() == 0) {
                    setText("No hay clientes registrados");
                } else {
                    setText("Selecciona un cliente");
                }

                return this;
            }
        });

        campoServicio.setRenderer(new DefaultListCellRenderer() {

            @Serial
            private static final long serialVersionUID = 1L;

            @Override
            public Component getListCellRendererComponent(
                    JList<?> lista, Object valor, int indice,
                    boolean seleccionado, boolean tieneFoco) {

                super.getListCellRendererComponent(lista, valor, indice, seleccionado, tieneFoco);

                if (valor instanceof ServicioTuristico servicio) {
                    setText(servicio.getNombre() + " — " + formatearPrecio(servicio.getPrecio()));
                } else {
                    setText("Selecciona un servicio turístico");
                }

                return this;
            }
        });
    }

    private void configurarEventos() {
        campoServicio.addActionListener(evento -> actualizarTotal());

        editorParticipantes.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent evento) {
                actualizarTotal();
            }

            @Override
            public void removeUpdate(DocumentEvent evento) {
                actualizarTotal();
            }

            @Override
            public void changedUpdate(DocumentEvent evento) {
                actualizarTotal();
            }
        });
    }

    @Override
    protected JComponent crearContenido() {
        JPanel contenido = new JPanel();
        contenido.setLayout(new BoxLayout(contenido, BoxLayout.Y_AXIS));
        contenido.setOpaque(false);

        contenido.add(crearSeccion("Datos de la reserva", crearCamposReserva()));
        contenido.add(Box.createVerticalStrut(TemaVisual.ESPACIO_LG));
        contenido.add(crearSeccion("Resumen económico", crearResumenEconomico()));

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

    private JPanel crearCamposReserva() {
        JPanel campos = new JPanel();
        campos.setLayout(new BoxLayout(campos, BoxLayout.Y_AXIS));
        campos.setOpaque(false);

        CampoFormulario cliente = new CampoFormulario("Cliente", campoCliente);
        CampoFormulario servicio = new CampoFormulario("Servicio turístico", campoServicio);

        JPanel datosReserva = new JPanel(new GridLayout(1, 2, TemaVisual.ESPACIO_LG, 0));
        datosReserva.setOpaque(false);

        datosReserva.add(new CampoFormulario("Fecha (AAAA-MM-DD)", campoFechaReserva, 10));
        datosReserva.add(new CampoFormulario("Cantidad de participantes", campoParticipantes));

        cliente.setAlignmentX(Component.LEFT_ALIGNMENT);
        servicio.setAlignmentX(Component.LEFT_ALIGNMENT);
        datosReserva.setAlignmentX(Component.LEFT_ALIGNMENT);

        campos.add(cliente);
        campos.add(Box.createVerticalStrut(TemaVisual.ESPACIO_LG));
        campos.add(servicio);
        campos.add(Box.createVerticalStrut(TemaVisual.ESPACIO_LG));
        campos.add(datosReserva);

        return campos;
    }

    private JPanel crearResumenEconomico() {
        JPanel resumen = new JPanel(new GridLayout(2, 2, TemaVisual.ESPACIO_MD, TemaVisual.ESPACIO_MD));
        resumen.setOpaque(false);

        JLabel tituloPrecio = new JLabel("Precio por participante");
        JLabel tituloTotal = new JLabel("Total de la reserva");

        tituloPrecio.setFont(TemaVisual.FUENTE_CUERPO);
        tituloTotal.setFont(TemaVisual.FUENTE_BOTON);

        tituloPrecio.setForeground(TemaVisual.TEXTO_SECUNDARIO);
        tituloTotal.setForeground(TemaVisual.TEXTO);

        etiquetaPrecio.setFont(TemaVisual.FUENTE_CUERPO);
        etiquetaPrecio.setForeground(TemaVisual.TEXTO);
        etiquetaPrecio.setHorizontalAlignment(JLabel.RIGHT);

        etiquetaTotal.setFont(TemaVisual.FUENTE_SUBTITULO);
        etiquetaTotal.setForeground(TemaVisual.PRIMARIO);
        etiquetaTotal.setHorizontalAlignment(JLabel.RIGHT);

        resumen.add(tituloPrecio);
        resumen.add(etiquetaPrecio);
        resumen.add(tituloTotal);
        resumen.add(etiquetaTotal);

        return resumen;
    }

    /**
     * Actualiza el selector con los clientes registrados en el sistema.
     * Conserva la selección anterior cuando el cliente continúa disponible.
     * Debe ejecutarse desde el hilo de despacho de eventos de Swing (EDT).
     */
    public void actualizarClientes() {
        Object clienteSeleccionado = campoCliente.getSelectedItem();
        List<Cliente> clientes = gestorEntidades.obtenerClientes();

        campoCliente.removeAllItems();

        for (Cliente cliente : clientes) {
            campoCliente.addItem(cliente);
        }

        campoCliente.setSelectedIndex(-1);

        if (clienteSeleccionado instanceof Cliente cliente && clientes.contains(cliente)) {
            campoCliente.setSelectedItem(cliente);
        }
    }

    private String formatearPrecio(long precio) {
        return "$" + NumberFormat.getIntegerInstance(Locale.forLanguageTag("es-CL")).format(precio) + " CLP";
    }

    private void actualizarTotal() {
        if (!(campoServicio.getSelectedItem() instanceof ServicioTuristico servicio)) {
            etiquetaPrecio.setText(formatearPrecio(0));
            etiquetaTotal.setText(formatearPrecio(0));
            return;
        }

        etiquetaPrecio.setText(formatearPrecio(servicio.getPrecio()));

        try {
            int participantes = Integer.parseInt(editorParticipantes.getText().strip());

            if (participantes <= 0) {
                etiquetaTotal.setText("—");
                return;
            }

            long total = (long) servicio.getPrecio() * participantes;
            etiquetaTotal.setText(formatearPrecio(total));

        } catch (NumberFormatException excepcion) {
            etiquetaTotal.setText("—");
        }
    }

    @Override
    protected void registrar() {
        JComponent campoActual = campoCliente;

        try {
            if (gestorEntidades.obtenerClientes().isEmpty()) {
                throw new IllegalArgumentException("Debes registrar al menos un cliente antes de crear una reserva.");
            }

            if (!(campoCliente.getSelectedItem() instanceof Cliente cliente)) {
                throw new IllegalArgumentException("Debes seleccionar un cliente.");
            }

            campoActual = campoServicio;

            if (!(campoServicio.getSelectedItem() instanceof ServicioTuristico servicio)) {
                throw new IllegalArgumentException("Debes seleccionar un servicio turístico.");
            }

            campoActual = campoFechaReserva;
            LocalDate fecha = Reserva.validarFechaReserva(LocalDate.parse(campoFechaReserva.getText().strip()));

            campoActual = editorParticipantes;
            int participantes = Integer.parseInt(editorParticipantes.getText().strip());

            Reserva reserva = new Reserva(cliente, servicio, fecha, participantes);

            campoParticipantes.setValue(participantes);
            gestorEntidades.agregarEntidad(reserva);

        } catch (DateTimeParseException excepcion) {
            CampoFormulario.mostrarError(campoActual, "La fecha debe ser válida y tener el formato AAAA-MM-DD.");
            return;

        } catch (NumberFormatException excepcion) {
            CampoFormulario.mostrarError(campoActual, "La cantidad de participantes debe ser un número entero positivo.");
            return;

        } catch (IllegalArgumentException excepcion) {
            CampoFormulario.mostrarError(campoActual, excepcion.getMessage());
            return;
        }

        JOptionPane.showMessageDialog(
                this,
                "La reserva se ha registrado correctamente.",
                "Registro exitoso",
                JOptionPane.INFORMATION_MESSAGE
        );

        limpiarFormulario();
    }

    @Override
    protected void limpiarFormulario() {
        campoCliente.setSelectedIndex(-1);
        campoServicio.setSelectedIndex(-1);
        campoFechaReserva.setText(LocalDate.now().toString());

        campoParticipantes.setValue(1);
        editorParticipantes.setValue(1);
        editorParticipantes.setText("1");

        actualizarTotal();

        campoCliente.requestFocusInWindow();
    }
}