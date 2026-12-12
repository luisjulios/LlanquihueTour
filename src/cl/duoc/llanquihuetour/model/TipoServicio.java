package cl.duoc.llanquihuetour.model;

/**
 * Define los tipos de servicios turísticos disponibles
 * y sus respectivas etiquetas descriptivas.
 */
public enum TipoServicio {

    RUTA_GASTRONOMICA("Ruta gastronómica"),
    PASEO_LACUSTRE("Paseo lacustre"),
    EXCURSION_CULTURAL("Excursión cultural");

    private final String etiqueta;

    TipoServicio(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    /**
     * Retorna la etiqueta descriptiva del tipo de servicio.
     *
     * @return etiqueta del tipo de servicio
     */
    public String getEtiqueta() {
        return etiqueta;
    }
}