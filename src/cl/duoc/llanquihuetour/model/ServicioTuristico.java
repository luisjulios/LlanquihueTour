package cl.duoc.llanquihuetour.model;
import java.text.NumberFormat;
import java.util.Locale;

import cl.duoc.llanquihuetour.utils.ColorConsola;
import cl.duoc.llanquihuetour.utils.Validador;


public abstract class ServicioTuristico {
    private String nombre;
    private double duracionHoras;
    private int precio;

    protected ServicioTuristico(String nombre, double duracionHoras, int precio) {
        setNombre(nombre);
        setDuracionHoras(duracionHoras);
        setPrecio(precio);
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = Validador.validarTexto(nombre, "Nombre");
    }

    public double getDuracionHoras() {
        return duracionHoras;
    }
    public void setDuracionHoras(double duracionHoras) {
        this.duracionHoras = Validador.validarPositivo(duracionHoras, "Duracion Horas");
    }

    public int getPrecio() {
        return precio;
    }
    public void setPrecio(int precio) {
        this.precio = Validador.validarPositivo(precio, "Precio");
    }

    @Override
    public String toString() {
        NumberFormat formatoMoneda = NumberFormat.getCurrencyInstance(Locale.of("es", "CL"));

        return """
        %-20s : %s
        %-20s : %.2f horas
        %-20s : %s
        """.formatted(
                "Nombre", nombre,
                "Duración", duracionHoras,
                "Precio", ColorConsola.colorear(formatoMoneda.format(precio), ColorConsola.VERDE));
    }

}
