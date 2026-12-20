package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.utils.Validador;
import cl.duoc.llanquihuetour.exceptions.CampoVacioException;

/**
 * Representa a una persona que presta servicios externos
 * a la agencia turística.
 * <p>
 * Extiende {@link Persona} incorporando información sobre su
 * especialidad, empresa, tarifa por servicio y disponibilidad.
 * Implementa {@link Registrable} para proporcionar un resumen
 * descriptivo de su información.
 */
public class ColaboradorExterno extends Persona implements Registrable {
    private String especialidad;
    private String empresa;
    private int tarifaPorServicio;
    private boolean disponible;

    /**
     * Inicializa un colaborador externo con sus datos personales
     * y profesionales, aplicando las reglas de validación.
     *
     * @param nombreCompleto    nombre obligatorio del colaborador de hasta 50 caracteres
     * @param email             correo obligatorio de hasta 50 caracteres que contenga {@code @}
     * @param telefono          teléfono obligatorio de hasta 9 dígitos
     * @param direccion         dirección no nula
     * @param especialidad      especialidad profesional obligatoria de hasta 50 caracteres
     * @param empresa           empresa obligatoria de hasta 50 caracteres
     * @param tarifaPorServicio tarifa por servicio en pesos chilenos,
     *                          mayor que cero
     * @param disponible        estado inicial de disponibilidad
     * @throws IllegalArgumentException si algún atributo no cumple
     *                                  las reglas de validación
     */
    public ColaboradorExterno(String nombreCompleto, String email, String telefono, Direccion direccion, String especialidad, String empresa, int tarifaPorServicio, boolean disponible) {
        super(nombreCompleto, email, telefono, direccion);
        setEspecialidad(especialidad);
        setEmpresa(empresa);
        setTarifaPorServicio(tarifaPorServicio);
        setDisponible(disponible);
    }

    public String getEspecialidad() {
        return especialidad;
    }

    /**
     * Establece la especialidad profesional del colaborador externo.
     *
     * @param especialidad especialidad profesional obligatoria de hasta 50 caracteres
     * @throws CampoVacioException      si la especialidad es nula,
     *                                  está vacía o contiene solo espacios
     * @throws IllegalArgumentException si supera los 50 caracteres
     */
    public final void setEspecialidad(String especialidad) {
        this.especialidad = Validador.validarTexto(especialidad, "Especialidad", Validador.LONGITUD_MAXIMA_TEXTO);
    }

    public String getEmpresa() {
        return empresa;
    }

    /**
     * Establece la empresa a la que pertenece el colaborador externo.
     *
     * @param empresa nombre obligatorio de la empresa de hasta 50 caracteres
     * @throws CampoVacioException      si la empresa es nula,
     *                                  está vacía o contiene solo espacios
     * @throws IllegalArgumentException si supera los 50 caracteres
     */
    public final void setEmpresa(String empresa) {
        this.empresa = Validador.validarTexto(empresa, "Empresa", Validador.LONGITUD_MAXIMA_TEXTO);
    }

    public int getTarifaPorServicio() {
        return tarifaPorServicio;
    }

    /**
     * Establece la tarifa que cobra el colaborador por servicio.
     *
     * @param tarifaPorServicio tarifa en pesos chilenos mayor que cero
     * @throws IllegalArgumentException si la tarifa no es positiva
     */
    public final void setTarifaPorServicio(int tarifaPorServicio) {
        this.tarifaPorServicio = Validador.validarPositivo(tarifaPorServicio, "Tarifa por servicio");
    }

    public boolean isDisponible() {
        return disponible;
    }

    /**
     * Actualiza el estado de disponibilidad del colaborador externo.
     *
     * @param disponible true si está disponible, false en caso contrario
     */
    public final void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String mostrarResumen() {
        return """
                Colaborador externo:
                    Nombre: %s
                    Especialidad: %s
                    Empresa: %s
                    Tarifa por servicio: $%d CLP
                    Estado: %s
                """.formatted(getNombreCompleto(), especialidad, empresa, tarifaPorServicio, isDisponible() ? "Disponible" : "No disponible");
    }

    @Override
    public String toString() {
        return "ColaboradorExterno{super=%s, especialidad='%s', empresa='%s', tarifaPorServicio=%d, disponible=%b}"
                .formatted(super.toString(), especialidad, empresa, tarifaPorServicio, disponible);
    }
}
