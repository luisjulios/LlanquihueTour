package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.utils.ColorConsola;
import cl.duoc.llanquihuetour.utils.Validador;


/**
 * Servicio turístico que incorpora un número positivo de paradas gastronómicas.
 */
public class RutaGastronomica extends ServicioTuristico {
    private int numeroDeParadas;

    /**
     * Inicializa los atributos y aplica sus reglas de validación.
     *
     * @param nombre nombre obligatorio del servicio
     * @param duracionHoras duración finita y mayor que cero, en horas
     * @param precio precio entero mayor que cero, en pesos chilenos
     * @param numeroDeParadas cantidad de paradas, mayor que cero
     * @throws IllegalArgumentException si un atributo no cumple las reglas indicadas
     */
    public RutaGastronomica(String nombre, double duracionHoras, int precio, int numeroDeParadas) {
        super(nombre, duracionHoras, precio);
        setNumeroDeParadas(numeroDeParadas);
    }

    public int getNumeroDeParadas() {
        return numeroDeParadas;
    }
    /**
     * Establece una cantidad de paradas estrictamente positiva.
     *
     * @param numeroDeParadas nuevo valor del atributo
     * @throws IllegalArgumentException si el número es menor o igual que cero
     */
    public void setNumeroDeParadas(int numeroDeParadas) {
        this.numeroDeParadas = Validador.validarPositivo(numeroDeParadas, "Numero de paradas");
    }

    /**
     * Amplía la ficha común con paradas y encabezado amarillo.
     *
     * @return ficha del servicio con colores ANSI y un salto de línea final
     */
    @Override
    public String toString() {
        return """
        %s
        %s
        %-20s : %d
        %s
        """.formatted(
                ColorConsola.colorear("══════ RUTA GASTRONÓMICA ══════", ColorConsola.AMARILLO),
                super.toString().stripTrailing(),
                "Paradas", numeroDeParadas,
                ColorConsola.colorear("════════════════════════════════", ColorConsola.AMARILLO)
        );
    }
}
