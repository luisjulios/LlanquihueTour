package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.utils.ColorConsola;
import cl.duoc.llanquihuetour.utils.Validador;

public class PaseoLacustre extends ServicioTuristico {
    private String tipoEmbarcacion;

    public PaseoLacustre(String nombre, double duracionHoras, int precio, String tipoEmbarcacion) {
        super(nombre, duracionHoras, precio);
        setTipoEmbarcacion(tipoEmbarcacion);
    }

    public String getTipoEmbarcacion() {
        return tipoEmbarcacion;
    }
    public void setTipoEmbarcacion(String tipoEmbarcacion) {
        this.tipoEmbarcacion = Validador.validarTexto(tipoEmbarcacion, "tipoEmbarcacion");
    }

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
