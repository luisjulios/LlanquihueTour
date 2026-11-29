package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.utils.ColorConsola;
import cl.duoc.llanquihuetour.utils.Validador;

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
    public void setLugarHistorico(String lugarHistorico) {
        this.lugarHistorico = Validador.validarTexto(lugarHistorico, "Lugar Histórico");
    }

    /**
     * Amplía la ficha común con lugar histórico y encabezado magenta.
     *
     * @return ficha del servicio con colores ANSI y un salto de línea final
     */
    @Override
    public String toString() {
        return """
        %s
        %s
        %-20s : %s
        %s
        """.formatted(
                ColorConsola.colorear("══════ EXCURSIÓN CULTURAL ══════", ColorConsola.MAGENTA),
                super.toString().stripTrailing(),
                "Lugar histórico", lugarHistorico,
                ColorConsola.colorear("════════════════════════════════", ColorConsola.MAGENTA)
        );
    }
}
