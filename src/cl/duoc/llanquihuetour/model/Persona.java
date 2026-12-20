package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.utils.Validador;

/**
 * Encapsula los datos de contacto de una persona y una dirección no nula.
 * El correo admite hasta 50 caracteres y su formato exige que contenga {@code @}.
 */
public class Persona {
    public static final int LONGITUD_MAXIMA_TELEFONO = 9;

    private String nombreCompleto;
    private String email;
    private String telefono;
    private Direccion direccion;

    /**
     * Inicializa los atributos y aplica sus reglas de validación.
     *
     * @param nombreCompleto nombre obligatorio de hasta 50 caracteres
     * @param email          correo obligatorio de hasta 50 caracteres que contenga {@code @}
     * @param telefono       teléfono obligatorio de hasta 9 dígitos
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
     * Establece el nombre obligatorio de hasta 50 caracteres.
     *
     * @param nombreCompleto nuevo valor del atributo
     * @throws cl.duoc.llanquihuetour.exceptions.CampoVacioException si el texto es nulo o está en blanco
     * @throws IllegalArgumentException si supera los 50 caracteres
     */
    public final void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = Validador.validarTexto(nombreCompleto, "nombreCompleto", Validador.LONGITUD_MAXIMA_TEXTO);
    }

    public String getEmail() {
        return email;
    }

    /**
     * Establece un correo de hasta 50 caracteres que contenga {@code @}; no valida su formato completo.
     *
     * @param email nuevo valor del atributo
     * @throws IllegalArgumentException si el texto es nulo, está en blanco, excede 50 caracteres o no contiene {@code @}
     */
    public final void setEmail(String email) {
        this.email = validarEmail(email);
    }

    /** Valida el correo con las mismas reglas utilizadas al asignarlo. */
    public static String validarEmail(String email) {
        String emailValidado = Validador.validarTexto(email, "email", Validador.LONGITUD_MAXIMA_TEXTO);

        if (!emailValidado.contains("@")) {
            throw new IllegalArgumentException("El email no tiene un formato válido");
        }
        return emailValidado;
    }

    public String getTelefono() {
        return telefono;
    }

    /**
     * Establece un teléfono obligatorio de hasta 9 dígitos, sin espacios ni prefijos con signos.
     *
     * @param telefono nuevo valor del atributo
     * @throws cl.duoc.llanquihuetour.exceptions.CampoVacioException si el texto es nulo o está en blanco
     * @throws IllegalArgumentException si excede 9 dígitos o contiene otros caracteres
     */
    public final void setTelefono(String telefono) {
        this.telefono = Validador.validarDigitos(telefono, "teléfono", LONGITUD_MAXIMA_TELEFONO);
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

    public String mostrarResumen() {
        return """
            Persona:
                Nombre: %s
                Email: %s
                Teléfono: %s
            %s
            """.formatted(nombreCompleto, email, telefono, direccion.mostrarResumen().stripTrailing());
    }

    @Override
    public String toString() {
        return "Persona{nombreCompleto='%s', email='%s', telefono='%s', direccion=%s}"
                .formatted(nombreCompleto, email, telefono, direccion);
    }
}

