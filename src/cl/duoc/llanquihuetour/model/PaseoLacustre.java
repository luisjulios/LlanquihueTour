package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.utils.Validador;

import java.util.List;

/**
 * Servicio turístico que identifica el tipo de embarcación utilizado.
 */
public class PaseoLacustre extends ServicioTuristico {
    private String tipoEmbarcacion;

    /**
     * Inicializa los atributos y aplica sus reglas de validación.
     *
     * @param nombre nombre obligatorio del servicio
     * @param duracionHoras duración finita y mayor que cero, en horas
     * @param precio precio entero mayor que cero, en pesos chilenos
     * @param tipoEmbarcacion tipo de embarcación obligatorio
     * @throws IllegalArgumentException si un atributo no cumple las reglas indicadas
     */
    public PaseoLacustre(String nombre, double duracionHoras, int precio, String tipoEmbarcacion) {
        super(nombre, duracionHoras, precio);
        setTipoEmbarcacion(tipoEmbarcacion);
    }

    public String getTipoEmbarcacion() {
        return tipoEmbarcacion;
    }

    /**
     * Establece el tipo de embarcación obligatorio.
     *
     * @param tipoEmbarcacion nuevo valor del atributo
     * @throws cl.duoc.llanquihuetour.exceptions.CampoVacioException si el texto es nulo o está en blanco
     */
    public final void setTipoEmbarcacion(String tipoEmbarcacion) {
        this.tipoEmbarcacion = Validador.validarTexto(tipoEmbarcacion, "tipoEmbarcacion");
    }

    @Override
    public TipoServicio getTipo() {
        return TipoServicio.PASEO_LACUSTRE;
    }

    @Override
    public InformacionServicio mostrarInformacion() {
        return new InformacionServicio(
                getTipo(),
                getNombre(),
                getDuracionHoras(),
                getPrecio(),
                List.of(new AtributoServicio("Tipo de embarcación", tipoEmbarcacion))
        );
    }

    /**
     * Retorna los atributos comunes y específicos del servicio en texto plano.
     *
     * @return información del paseo lacustre
     */
    @Override
    public String toString() {
        return """
                %s
                Tipo de embarcación: %s
                """.formatted(super.toString().stripTrailing(), tipoEmbarcacion);
    }
}