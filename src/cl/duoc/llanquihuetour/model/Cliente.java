package cl.duoc.llanquihuetour.model;

/**
 * Representa a un cliente que puede contratar servicios turísticos.
 * Reutiliza los datos personales y las validaciones de Persona.
 */
public class Cliente extends Persona implements Registrable {

    /**
     * Inicializa un cliente con sus datos personales y de contacto.
     *
     * @param nombreCompleto nombre obligatorio de hasta 50 caracteres
     * @param email          correo obligatorio de hasta 50 caracteres que contenga {@code @}
     * @param telefono       teléfono obligatorio de hasta 9 dígitos
     * @param direccion      dirección no nula, almacenada por referencia
     * @throws IllegalArgumentException si un atributo no cumple las reglas de validación
     */
    public Cliente(String nombreCompleto, String email, String telefono, Direccion direccion) {
        super(nombreCompleto, email, telefono, direccion);
    }

    @Override
    public String mostrarResumen() {
        return """
                Cliente:
                    Nombre: %s
                    Email: %s
                    Teléfono: %s
                """.formatted(getNombreCompleto(), getEmail(), getTelefono());
    }

    @Override
    public String toString() {
        return "Cliente{super=%s}".formatted(super.toString());
    }
}
