package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.utils.Validador;

import java.util.List;

/**
 * Servicio turístico que identifica el lugar histórico visitado.
 */
public class ExcursionCultural extends ServicioTuristico {
    private String lugarHistorico;

    /**
     * Inicializa los atributos y aplica sus reglas de validación.
     *
     * @param nombre nombre obligatorio del servicio
     * @param duracionHoras duración finita y mayor que cero, en horas
     * @param precio precio entero mayor que cero, en pesos chilenos
     * @param lugarHistorico lugar histórico obligatorio
     * @throws IllegalArgumentException si un atributo no cumple las reglas indicadas
     */
    public ExcursionCultural(String nombre, double duracionHoras, int precio, String lugarHistorico) {
        super(nombre, duracionHoras, precio);
        setLugarHistorico(lugarHistorico);
    }

    public String getLugarHistorico() {
        return lugarHistorico;
    }

    /**
     * Establece el lugar histórico obligatorio.
     *
     * @param lugarHistorico nuevo valor del atributo
     * @throws cl.duoc.llanquihuetour.exceptions.CampoVacioException si el texto es nulo o está en blanco
     */
    public final void setLugarHistorico(String lugarHistorico) {
        this.lugarHistorico = Validador.validarTexto(lugarHistorico, "Lugar Histórico");
    }

    @Override
    public TipoServicio getTipo() {
        return TipoServicio.EXCURSION_CULTURAL;
    }

    @Override
    public InformacionServicio obtenerInformacion() {
        return new InformacionServicio(
                getTipo(),
                getNombre(),
                getDuracionHoras(),
                getPrecio(),
                List.of(new AtributoServicio("Lugar histórico", lugarHistorico))
        );
    }

    /**
     * Retorna los atributos comunes y específicos del servicio en texto plano.
     *
     * @return información de la excursión cultural
     */
    @Override
    public String toString() {
        return """
                %s
                Lugar histórico: %s
                """.formatted(super.toString().stripTrailing(), lugarHistorico);
    }
}