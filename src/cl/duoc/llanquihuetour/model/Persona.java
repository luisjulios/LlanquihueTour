package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.utils.Validador;

/**
 * Encapsula los datos de contacto de una persona y una dirección no nula.
 * La validación del correo exige únicamente que contenga el carácter {@code @}.
 */
public class Persona {
    private String nombreCompleto;
    private String email;
    private String telefono;
    private Direccion direccion;

    /**
     * Inicializa los atributos y aplica sus reglas de validación.
     *
     * @param nombreCompleto nombre obligatorio
     * @param email          correo obligatorio que contenga {@code @}
     * @param telefono       teléfono obligatorio, sin validación de formato
     * @param direccion      dirección no nula, almacenada por referencia
     * @throws IllegalArgumentException si un atributo no cumple las reglas indicadas
     */
    public Persona(String nombreCompleto, String email, String telefono, Direccion direccion) {
        setNombreCompleto(nombreCompleto);
        setEmail(email);
        setTelefono(telefono);
        setDireccion(direccion);
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    /**
     * Establece el nombre obligatorio.
     *
     * @param nombreCompleto nuevo valor del atributo
     * @throws cl.duoc.llanquihuetour.exceptions.CampoVacioException si el texto es nulo o está en blanco
     */
    public final void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = Validador.validarTexto(nombreCompleto, "nombreCompleto");
    }

    public String getEmail() {
        return email;
    }

    /**
     * Establece un correo no vacío que contenga {@code @}; no valida su formato completo.
     *
     * @param email nuevo valor del atributo
     * @throws IllegalArgumentException si el texto es nulo, está en blanco o no contiene {@code @}
     */
    public final void setEmail(String email) {
        String emailValidado = Validador.validarTexto(email, "email");

        if (!emailValidado.contains("@")) {
            throw new IllegalArgumentException("El email no tiene un formato válido");
        }
        this.email = emailValidado;
    }

    public String getTelefono() {
        return telefono;
    }

    /**
     * Establece un teléfono obligatorio, sin comprobar su formato.
     *
     * @param telefono nuevo valor del atributo
     * @throws cl.duoc.llanquihuetour.exceptions.CampoVacioException si el texto es nulo o está en blanco
     */
    public final void setTelefono(String telefono) {
        this.telefono = Validador.validarTexto(telefono, "teléfono");
    }

    /**
     * Devuelve la dirección asociada, sin copia defensiva.
     *
     * @return la misma instancia mutable almacenada en la persona
     */
    public Direccion getDireccion() {
        return direccion;
    }

    /**
     * Asocia la dirección recibida sin crear una copia.
     *
     * @param direccion nuevo valor del atributo
     * @throws IllegalArgumentException si la dirección es nula
     */
    public final void setDireccion(Direccion direccion) {
        if (direccion == null) {
            throw new IllegalArgumentException("La dirección es requerida");
        }
        this.direccion = direccion;
    }

    @Override
    public String toString() {
        return """
                Persona:
                    Nombre: %s
                    Email: %s
                    Teléfono: %s
                %s
                """.formatted(nombreCompleto, email, telefono, direccion);
    }
}

