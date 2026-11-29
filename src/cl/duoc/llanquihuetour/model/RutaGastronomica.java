package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.utils.ColorConsola;
import cl.duoc.llanquihuetour.utils.Validador;


public class RutaGastronomica extends ServicioTuristico {
    private int numeroDeParadas;

    public RutaGastronomica(String nombre, double duracionHoras, int precio, int numeroDeParadas) {
        super(nombre, duracionHoras, precio);
        setNumeroDeParadas(numeroDeParadas);
    }

    public int getNumeroDeParadas() {
        return numeroDeParadas;
    }
    public void setNumeroDeParadas(int numeroDeParadas) {
        this.numeroDeParadas = Validador.validarPositivo(numeroDeParadas, "Numero de paradas");
    }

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
