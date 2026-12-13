package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.utils.Validador;

/**
 * Agrupa los datos obligatorios de una dirección; el número se conserva como texto.
 */
public class Direccion {
    private String calle;
    private String numero;
    private String ciudad;
    private String region;


    /**
     * Inicializa los atributos y aplica sus reglas de validación.
     *
     * @param calle  calle obligatoria
     * @param numero número de domicilio como texto obligatorio
     * @param ciudad ciudad obligatoria
     * @param region región obligatoria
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
     * Establece la calle obligatoria.
     *
     * @param calle nuevo valor del atributo
     * @throws cl.duoc.llanquihuetour.exceptions.CampoVacioException si el texto es nulo o está en blanco
     */
    public final void setCalle(String calle) {
        this.calle = Validador.validarTexto(calle, "calle");
    }

    public String getNumero() {
        return numero;
    }

    /**
     * Establece el número como texto obligatorio, sin exigir un formato numérico.
     *
     * @param numero nuevo valor del atributo
     * @throws cl.duoc.llanquihuetour.exceptions.CampoVacioException si el texto es nulo o está en blanco
     */
    public final void setNumero(String numero) {
        this.numero = Validador.validarTexto(numero, "numero");
    }

    public String getCiudad() {
        return ciudad;
    }

    /**
     * Establece la ciudad obligatoria.
     *
     * @param ciudad nuevo valor del atributo
     * @throws cl.duoc.llanquihuetour.exceptions.CampoVacioException si el texto es nulo o está en blanco
     */
    public final void setCiudad(String ciudad) {
        this.ciudad = Validador.validarTexto(ciudad, "ciudad");
    }

    public String getRegion() {
        return region;
    }

    /**
     * Establece la región obligatoria.
     *
     * @param region nuevo valor del atributo
     * @throws cl.duoc.llanquihuetour.exceptions.CampoVacioException si el texto es nulo o está en blanco
     */
    public final void setRegion(String region) {
        this.region = Validador.validarTexto(region, "region");
    }

    @Override
    public String toString() {
        return """
                Dirección:
                    Calle: %s
                    Número: %s
                    Ciudad: %s
                    Region: %s
                """.formatted(calle, numero, ciudad, region);
    }
}

