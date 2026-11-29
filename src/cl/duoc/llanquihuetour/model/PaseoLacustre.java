package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.utils.ColorConsola;
import cl.duoc.llanquihuetour.utils.Validador;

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
    public void setTipoEmbarcacion(String tipoEmbarcacion) {
        this.tipoEmbarcacion = Validador.validarTexto(tipoEmbarcacion, "tipoEmbarcacion");
    }

    /**
     * Amplía la ficha común con embarcación y encabezado azul.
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
                ColorConsola.colorear("══════ PASEO LACUSTRE ══════", ColorConsola.AZUL),
                super.toString().stripTrailing(),
                "Tipo de embarcación", tipoEmbarcacion,
                ColorConsola.colorear("════════════════════════════════", ColorConsola.AZUL)
        );
    }
}
