package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.utils.ColorConsola;
import cl.duoc.llanquihuetour.utils.Validador;

public class ExcursionCultural extends ServicioTuristico {
    private String lugarHistorico;

    public ExcursionCultural(String nombre, double duracionHoras, int precio, String lugarHistorico) {
        super(nombre, duracionHoras, precio);
        setLugarHistorico(lugarHistorico);
    }

    public String getLugarHistorico() {
        return lugarHistorico;
    }
    public void setLugarHistorico(String lugarHistorico) {
        this.lugarHistorico = Validador.validarTexto(lugarHistorico, "Lugar Histórico");
    }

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
