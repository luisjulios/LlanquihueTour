package cl.duoc.llanquihuetour.model;

/**
 * Define el contrato común para las entidades registrables
 * de la agencia turística.
 */
public interface Registrable {

    /**
     * Obtiene un resumen descriptivo de la entidad.
     *
     * @return resumen con la información relevante de la entidad.
     */
    String mostrarResumen();
}