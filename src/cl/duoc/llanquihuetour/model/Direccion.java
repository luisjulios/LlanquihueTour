package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.utils.Validador;

/**
 * Agrupa los datos obligatorios de una dirección; el número se conserva como texto.
 */
public class Direccion {
    public static final int LONGITUD_MAXIMA_NUMERO = 6;

    private String calle;
    private String numero;
    private String ciudad;
    private String region;


    /**
     * Inicializa los atributos y aplica sus reglas de validación.
     *
     * @param calle  calle obligatoria de hasta 50 caracteres
     * @param numero número obligatorio de hasta 6 dígitos, conservado como texto
     * @param ciudad ciudad obligatoria de hasta 50 caracteres
     * @param region región obligatoria de hasta 50 caracteres
     * @throws IllegalArgumentException si un atributo no cumple las reglas indicadas
     */
    public Direccion(String calle, String numero, String ciudad, String region) {
        setCalle(calle);
        setNumero(numero);
        setCiudad(ciudad);
        setRegion(region);
    }

    public String getCalle() {
        return calle;
    }

    /**
     * Establece la calle obligatoria de hasta 50 caracteres.
     *
     * @param calle nuevo valor del atributo
     * @throws cl.duoc.llanquihuetour.exceptions.CampoVacioException si el texto es nulo o está en blanco
     * @throws IllegalArgumentException si supera los 50 caracteres
     */
    public final void setCalle(String calle) {
        this.calle = Validador.validarTexto(calle, "calle", Validador.LONGITUD_MAXIMA_TEXTO);
    }

    public String getNumero() {
        return numero;
    }

    /**
     * Establece el número como texto obligatorio, de hasta 6 dígitos.
     *
     * @param numero nuevo valor del atributo
     * @throws cl.duoc.llanquihuetour.exceptions.CampoVacioException si el texto es nulo o está en blanco
     * @throws IllegalArgumentException si excede 6 dígitos o contiene otros caracteres
     */
    public final void setNumero(String numero) {
        this.numero = Validador.validarDigitos(numero, "número de domicilio", LONGITUD_MAXIMA_NUMERO);
    }

    public String getCiudad() {
        return ciudad;
    }

    /**
     * Establece la ciudad obligatoria de hasta 50 caracteres.
     *
     * @param ciudad nuevo valor del atributo
     * @throws cl.duoc.llanquihuetour.exceptions.CampoVacioException si el texto es nulo o está en blanco
     * @throws IllegalArgumentException si supera los 50 caracteres
     */
    public final void setCiudad(String ciudad) {
        this.ciudad = Validador.validarTexto(ciudad, "ciudad", Validador.LONGITUD_MAXIMA_TEXTO);
    }

    public String getRegion() {
        return region;
    }

    /**
     * Establece la región obligatoria de hasta 50 caracteres.
     *
     * @param region nuevo valor del atributo
     * @throws cl.duoc.llanquihuetour.exceptions.CampoVacioException si el texto es nulo o está en blanco
     * @throws IllegalArgumentException si supera los 50 caracteres
     */
    public final void setRegion(String region) {
        this.region = Validador.validarTexto(region, "region", Validador.LONGITUD_MAXIMA_TEXTO);
    }

    public String mostrarResumen() {
        return """
            Dirección:
                Calle: %s
                Número: %s
                Ciudad: %s
                Región: %s
            """.formatted(calle, numero, ciudad, region);
    }

    @Override
    public String toString() {
        return "Direccion{calle='%s', numero='%s', ciudad='%s', region='%s'}"
                .formatted(calle, numero, ciudad, region);
    }
}

