package cl.duoc.llanquihuetour.ui.gui.componentes;

import cl.duoc.llanquihuetour.model.Cliente;
import cl.duoc.llanquihuetour.model.ColaboradorExterno;
import cl.duoc.llanquihuetour.model.GuiaTuristico;
import cl.duoc.llanquihuetour.model.Registrable;
import cl.duoc.llanquihuetour.model.Reserva;
import cl.duoc.llanquihuetour.model.Vehiculo;
import cl.duoc.llanquihuetour.ui.gui.tema.TemaVisual;
import javax.swing.BorderFactory;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.Serial;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

/**
 * Presenta entidades registrables en una tabla no editable y permite
 * consultar su resumen mediante doble clic, sin depender de un gestor.
 */
public final class TablaEntidades extends JScrollPane {

    @Serial
    private static final long serialVersionUID = 1L;

    private final DefaultTableModel modelo;
    private final JTable tabla;
    // Este componente gráfico no se serializa.
    @SuppressWarnings("serial")
    private List<Registrable> entidades = List.of();

    /**
     * Construye la tabla vacía con los estilos compartidos.
     * Debe ejecutarse en el EDT.
     */
    public TablaEntidades() {
        modelo = new DefaultTableModel(
                new String[]{"Tipo de entidad", "Identificación", "Información principal", "Estado"}, 0) {
            @Serial
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tabla = new JTable(modelo);
        tabla.setFont(TemaVisual.FUENTE_CUERPO);
        tabla.setForeground(TemaVisual.TEXTO);
        tabla.setBackground(TemaVisual.SUPERFICIE);
        tabla.setSelectionBackground(TemaVisual.PRIMARIO_CLARO);
        tabla.setSelectionForeground(TemaVisual.TEXTO);
        tabla.setRowHeight(TemaVisual.ALTO_FILA_TABLA);
        tabla.setGridColor(TemaVisual.BORDE);
        tabla.setShowHorizontalLines(true);
        tabla.setShowVerticalLines(false);
        tabla.setFillsViewportHeight(true);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setIntercellSpacing(new Dimension(0, 1));
        configurarEstilosTabla(tabla);
        tabla.getColumnModel().getColumn(0).setPreferredWidth(145);
        tabla.getColumnModel().getColumn(1).setPreferredWidth(175);
        tabla.getColumnModel().getColumn(2).setPreferredWidth(340);
        tabla.getColumnModel().getColumn(3).setPreferredWidth(105);
        tabla.setToolTipText("Haz doble clic en una fila para consultar su resumen.");

        tabla.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evento) {
                int fila = tabla.rowAtPoint(evento.getPoint());

                if (evento.getClickCount() == 2 && fila >= 0) {
                    mostrarDetalleEntidad(TablaEntidades.this.entidades.get(tabla.convertRowIndexToModel(fila)));
                }
            }
        });

        setViewportView(tabla);
        setBorder(BorderFactory.createEmptyBorder());
        getViewport().setBackground(TemaVisual.SUPERFICIE);
        setPreferredSize(new Dimension(0, TemaVisual.ALTO_FILA_TABLA * 5));
        setMinimumSize(new Dimension(0, 0));

    }

    private void configurarEstilosTabla(JTable tabla) {
        JTableHeader encabezado = tabla.getTableHeader();
        encabezado.setPreferredSize(new Dimension(0, TemaVisual.ALTO_FILA_TABLA));
        encabezado.setReorderingAllowed(false);
        encabezado.setResizingAllowed(true);

        encabezado.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Serial
            private static final long serialVersionUID = 1L;

            @Override
            public Component getTableCellRendererComponent(JTable tabla, Object valor, boolean seleccionado, boolean tieneFoco, int fila, int columna) {
                super.getTableCellRendererComponent(tabla, valor, seleccionado, tieneFoco, fila, columna);
                setFont(TemaVisual.FUENTE_BOTON);
                setBackground(TemaVisual.FONDO);
                setForeground(TemaVisual.TEXTO);
                setHorizontalAlignment(SwingConstants.LEFT);
                setOpaque(true);
                setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(0, 0, 1, 0, TemaVisual.BORDE),
                        BorderFactory.createEmptyBorder(0, TemaVisual.ESPACIO_SM, 0, TemaVisual.ESPACIO_SM)
                ));
                return this;
            }
        });

        tabla.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Serial
            private static final long serialVersionUID = 1L;

            @Override
            public Component getTableCellRendererComponent(JTable tabla, Object valor, boolean seleccionado, boolean tieneFoco, int fila, int columna) {
                super.getTableCellRendererComponent(tabla, valor, seleccionado, tieneFoco, fila, columna);
                setBorder(BorderFactory.createCompoundBorder(
                        tieneFoco ? BorderFactory.createLineBorder(TemaVisual.PRIMARIO) : BorderFactory.createEmptyBorder(1, 1, 1, 1),
                        BorderFactory.createEmptyBorder(0, TemaVisual.ESPACIO_SM - 1, 0, TemaVisual.ESPACIO_SM - 1)
                ));
                return this;
            }
        });
    }

    private Object[] crearFilaEntidad(Registrable entidad) {
        return switch (entidad) {
            case Reserva reserva -> new Object[]{
                    "Reserva", reserva.getCliente().getNombreCompleto(),
                    reserva.getServicio().getNombre() + " · $" + NumberFormat.getIntegerInstance(Locale.forLanguageTag("es-CL")).format(reserva.calcularTotal()),
                    "Registrada"
            };
            case Cliente cliente -> new Object[]{
                    "Cliente", cliente.getNombreCompleto(), cliente.getEmail(), "Registrado"
            };
            case GuiaTuristico guia -> new Object[]{
                    "Guía turístico", guia.getNombreCompleto(), guia.getEspecialidad(),
                    guia.isActivo() ? "Activo" : "Inactivo"
            };
            case Vehiculo vehiculo -> new Object[]{
                    "Vehículo", vehiculo.getPatente(), vehiculo.getMarca() + " " + vehiculo.getModelo() + " · " + vehiculo.getCapacidadPasajeros() + " pasajeros",
                    vehiculo.isDisponible() ? "Disponible" : "No disponible"
            };
            case ColaboradorExterno colaborador -> new Object[]{
                    "Colaborador externo", colaborador.getNombreCompleto(), colaborador.getEspecialidad() + " · " + colaborador.getEmpresa(),
                    colaborador.isDisponible() ? "Disponible" : "No disponible"
            };
            default -> new Object[]{entidad.getClass().getSimpleName(), "—", "Consultar resumen", "Registrada"};
        };
    }

    private void mostrarDetalleEntidad(Registrable entidad) {
        new DialogoDetalleEntidad(SwingUtilities.getWindowAncestor(this), entidad).mostrar();
    }

    /**
     * Sustituye las filas respetando el orden recibido y conserva una copia
     * de la lista para asociar cada fila con su entidad.
     * Debe ejecutarse desde el EDT.
     *
     * @param entidades entidades que se mostrarán
     * @throws NullPointerException si la lista o alguna entidad es nula
     */
    public void actualizarEntidades(List<Registrable> entidades) {
        this.entidades = List.copyOf(entidades);
        tabla.clearSelection();
        modelo.setRowCount(0);
        for (Registrable entidad : this.entidades) {
            modelo.addRow(crearFilaEntidad(entidad));
        }
        getVerticalScrollBar().setValue(0);
    }
}
