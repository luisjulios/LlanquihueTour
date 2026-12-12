package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.utils.Validador;

import java.util.List;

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
    public final void setNumeroDeParadas(int numeroDeParadas) {
        this.numeroDeParadas = Validador.validarPositivo(numeroDeParadas, "Numero de paradas");
    }

    @Override
    public TipoServicio getTipo() {
        return TipoServicio.RUTA_GASTRONOMICA;
    }

    @Override
    public InformacionServicio mostrarInformacion() {
        return new InformacionServicio(
                getTipo(),
                getNombre(),
                getDuracionHoras(),
                getPrecio(),
                List.of(new AtributoServicio("Paradas", String.valueOf(numeroDeParadas)))
        );
    }

    /**
     * Retorna los atributos comunes y específicos del servicio en texto plano.
     *
     * @return información de la ruta gastronómica
     */
    @Override
    public String toString() {
        return """
                %s
                Paradas: %d
                """.formatted(super.toString().stripTrailing(), numeroDeParadas);
    }
}