package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.utils.Validador;

import java.time.LocalDate;

/**
 * Representa la reserva de un servicio turístico realizada por un cliente
 * para una fecha determinada y una cantidad de participantes.
 */
public class Reserva implements Registrable {

    private Cliente cliente;
    private ServicioTuristico servicio;
    private LocalDate fechaReserva;
    private int cantidadParticipantes;

    /**
     * Inicializa una reserva y aplica las reglas de validación de sus atributos.
     *
     * @param cliente               cliente que realiza la reserva
     * @param servicio              servicio turístico contratado
     * @param fechaReserva          fecha del servicio, igual o posterior a la actual
     * @param cantidadParticipantes cantidad de participantes mayor que cero
     * @throws IllegalArgumentException si algún atributo no cumple las reglas de validación
     */
    public Reserva(Cliente cliente, ServicioTuristico servicio, LocalDate fechaReserva, int cantidadParticipantes) {
        setCliente(cliente);
        setServicio(servicio);
        setFechaReserva(fechaReserva);
        setCantidadParticipantes(cantidadParticipantes);
    }

    public Cliente getCliente() {
        return cliente;
    }

    /**
     * Asocia el cliente que realiza la reserva.
     *
     * @param cliente cliente asociado
     * @throws IllegalArgumentException si el cliente es nulo
     */
    public final void setCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("El cliente es requerido");
        }

        this.cliente = cliente;
    }

    public ServicioTuristico getServicio() {
        return servicio;
    }

    /**
     * Asocia el servicio turístico contratado.
     *
     * @param servicio servicio turístico asociado
     * @throws IllegalArgumentException si el servicio es nulo
     */
    public final void setServicio(ServicioTuristico servicio) {
        if (servicio == null) {
            throw new IllegalArgumentException("El servicio turístico es requerido");
        }

        this.servicio = servicio;
    }

    public LocalDate getFechaReserva() {
        return fechaReserva;
    }

    /**
     * Establece la fecha en que se realizará el servicio turístico.
     *
     * @param fechaReserva fecha del servicio
     * @throws IllegalArgumentException si la fecha es nula o anterior a la actual
     */
    public final void setFechaReserva(LocalDate fechaReserva) {
        this.fechaReserva = validarFechaReserva(fechaReserva);
    }

    public int getCantidadParticipantes() {
        return cantidadParticipantes;
    }

    /**
     * Establece la cantidad de participantes de la reserva.
     *
     * @param cantidadParticipantes cantidad mayor que cero
     * @throws IllegalArgumentException si la cantidad es menor o igual que cero
     */
    public final void setCantidadParticipantes(int cantidadParticipantes) {
        this.cantidadParticipantes = Validador.validarPositivo(cantidadParticipantes, "cantidad de participantes");
    }

    /**
     * Calcula el importe de la reserva utilizando el precio vigente
     * del servicio por participante.
     *
     * @return importe total en pesos chilenos
     */
    public long calcularTotal() {
        return (long) servicio.getPrecio() * cantidadParticipantes;
    }

    /**
     * Valida que la fecha del servicio sea igual o posterior a la fecha actual.
     *
     * @param fechaReserva fecha que se validará
     * @return fecha validada
     * @throws IllegalArgumentException si la fecha es nula o anterior a la actual
     */
    public static LocalDate validarFechaReserva(LocalDate fechaReserva) {
        if (fechaReserva == null) {
            throw new IllegalArgumentException("La fecha de reserva es requerida");
        }

        if (fechaReserva.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de reserva no puede ser anterior a la fecha actual");
        }

        return fechaReserva;
    }

    @Override
    public String mostrarResumen() {
        return """
                Reserva:
                    Cliente: %s
                    Servicio: %s
                    Fecha: %s
                    Participantes: %d
                    Total: $%,d CLP
                """.formatted(cliente.getNombreCompleto(), servicio.getNombre(), fechaReserva, cantidadParticipantes, calcularTotal());
    }

    @Override
    public String toString() {
        return "Reserva{cliente=%s, servicio=%s, fechaReserva=%s, cantidadParticipantes=%d}"
                .formatted(cliente, servicio, fechaReserva, cantidadParticipantes);
    }
}