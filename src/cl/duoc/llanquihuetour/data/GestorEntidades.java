package cl.duoc.llanquihuetour.data;

import cl.duoc.llanquihuetour.model.ColaboradorExterno;
import cl.duoc.llanquihuetour.model.GuiaTuristico;
import cl.duoc.llanquihuetour.model.Registrable;
import cl.duoc.llanquihuetour.model.Vehiculo;
import cl.duoc.llanquihuetour.model.Cliente;
import cl.duoc.llanquihuetour.model.Reserva;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Gestiona una colección dinámica de entidades registrables
 * de la agencia turística.
 * <p>
 * Permite registrar entidades, consultar sus resúmenes mediante
 * polimorfismo y calcular indicadores operativos mediante la
 * identificación de sus tipos específicos.
 */
public class GestorEntidades {

    private final List<Registrable> entidades = new ArrayList<>();

    /**
     * Incorpora una entidad registrable a la colección.
     *
     * @param entidad entidad que se desea registrar
     * @throws NullPointerException si la entidad es nula
     */
    public void agregarEntidad(Registrable entidad) {
        Objects.requireNonNull(entidad, "La entidad no puede ser nula");
        entidades.add(entidad);
    }

    /**
     * Obtiene una copia no modificable de las entidades registradas.
     * <p>
     * La copia protege la estructura de la colección, pero conserva
     * las referencias a las entidades originales.
     *
     * @return lista no modificable de entidades registradas
     */
    public List<Registrable> obtenerEntidades() {
        return List.copyOf(entidades);
    }

    /**
     * Obtiene los clientes registrados mediante la identificación
     * de su tipo dentro de la colección de entidades.
     *
     * @return lista no modificable de clientes en orden de registro,
     * vacía si no existen clientes registrados
     */
    public List<Cliente> obtenerClientes() {
        List<Cliente> clientes = new ArrayList<>();

        for (Registrable entidad : entidades) {
            if (entidad instanceof Cliente cliente) {
                clientes.add(cliente);
            }
        }

        return List.copyOf(clientes);
    }

    /**
     * Obtiene las reservas registradas mediante la identificación
     * de su tipo dentro de la colección de entidades.
     *
     * @return lista no modificable de reservas en orden de registro,
     * vacía si no existen reservas registradas
     */
    public List<Reserva> obtenerReservas() {
        List<Reserva> reservas = new ArrayList<>();

        for (Registrable entidad : entidades) {
            if (entidad instanceof Reserva reserva) {
                reservas.add(reserva);
            }
        }

        return List.copyOf(reservas);
    }

    /**
     * Obtiene los resúmenes de las entidades registradas mediante
     * la invocación polimórfica de {@link Registrable#mostrarResumen()}.
     *
     * @return lista de resúmenes en orden de registro,
     * vacía si no existen entidades registradas
     */
    public List<String> obtenerResumenes() {
        List<String> resumenes = new ArrayList<>();
        for (Registrable entidad : entidades) {
            resumenes.add(entidad.mostrarResumen());
        }
        return resumenes;
    }

    /**
     * Contabiliza los guías turísticos que se encuentran activos.
     *
     * @return cantidad de guías turísticos activos
     */
    public int contarGuiasActivos() {
        int contador = 0;
        for (Registrable entidad : entidades) {
            if (entidad instanceof GuiaTuristico guia && guia.isActivo()) {
                contador++;
            }
        }
        return contador;
    }

    /**
     * Calcula la capacidad total de pasajeros de los vehículos
     * que se encuentran disponibles.
     *
     * @return capacidad total de pasajeros disponible,
     * cero si no existen vehículos disponibles
     */
    public int calcularCapacidadTransporteDisponible() {
        int capacidadTotal = 0;
        for (Registrable entidad : entidades) {
            if (entidad instanceof Vehiculo vehiculo && vehiculo.isDisponible()) {
                capacidadTotal += vehiculo.getCapacidadPasajeros();
            }
        }
        return capacidadTotal;
    }

    /**
     * Contabiliza los colaboradores externos que se encuentran
     * disponibles para prestar servicios a la agencia.
     *
     * @return cantidad de colaboradores externos disponibles
     */
    public int contarColaboradoresDisponibles() {
        int colaboradoresDisponibles = 0;
        for (Registrable entidad : entidades) {
            if (entidad instanceof ColaboradorExterno colaboradorExterno && colaboradorExterno.isDisponible()) {
                colaboradoresDisponibles++;
            }
        }
        return colaboradoresDisponibles;
    }

}
