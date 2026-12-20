package cl.duoc.llanquihuetour.model;

import java.time.LocalDate;

/**
 * Especializa una persona con su fecha de ingreso y estado activo.
 */
public class Empleado extends Persona {
    private LocalDate fechaIngreso;
    private boolean activo;

    /**
     * Inicializa los atributos y aplica sus reglas de validación.
     *
     * @param nombreCompleto nombre obligatorio de hasta 50 caracteres
     * @param email          correo obligatorio de hasta 50 caracteres que contenga {@code @}
     * @param telefono       teléfono obligatorio de hasta 9 dígitos
     * @param direccion      dirección no nula, almacenada por referencia
     * @param fechaIngreso   fecha no nula ni posterior a hoy
     * @param activo         estado inicial del empleado
     * @throws IllegalArgumentException si un atributo no cumple las reglas indicadas
     */
    public Empleado(String nombreCompleto, String email, String telefono, Direccion direccion, LocalDate fechaIngreso, boolean activo) {
        super(nombreCompleto, email, telefono, direccion);
        setFechaIngreso(fechaIngreso);
        this.activo = activo;
    }

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    /**
     * Establece la fecha de ingreso comparándola con {@link LocalDate#now()}.
     *
     * @param fechaIngreso nuevo valor del atributo
     * @throws IllegalArgumentException si la fecha es nula o futura
     */
    public final void setFechaIngreso(LocalDate fechaIngreso) {
        this.fechaIngreso = validarFechaIngreso(fechaIngreso);
    }

    /**
     * Valida que la fecha de ingreso no sea nula ni futura.
     */
    public static LocalDate validarFechaIngreso(LocalDate fechaIngreso) {
        if (fechaIngreso == null || fechaIngreso.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de ingreso debe ser válida y no puede ser futura");
        }
        return fechaIngreso;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    @Override
    public String mostrarResumen() {
        return """
                %s
                Empleado:
                    Fecha de ingreso: %s
                    Estado: %s
                """.formatted(super.mostrarResumen().stripTrailing(), fechaIngreso, activo ? "Activo" : "Inactivo");
    }

    @Override
    public String toString() {
        return "Empleado{super=%s, fechaIngreso=%s, activo=%b}"
                .formatted(super.toString(), fechaIngreso, activo);
    }
}
