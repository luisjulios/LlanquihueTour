package cl.duoc.llanquihuetour.model;
import java.text.NumberFormat;
import java.util.Locale;

import cl.duoc.llanquihuetour.utils.ColorConsola;
import cl.duoc.llanquihuetour.utils.Validador;


/**
 * Base abstracta de los servicios turísticos con nombre, duración y precio en pesos chilenos.
 * Centraliza las validaciones y la representación común utilizada por las subclases.
 */
public abstract class ServicioTuristico {
    private String nombre;
    private double duracionHoras;
    private int precio;

    /**
     * Inicializa los atributos y aplica sus reglas de validación.
     *
     * @param nombre nombre obligatorio del servicio
     * @param duracionHoras duración finita y mayor que cero, en horas
     * @param precio precio entero mayor que cero, en pesos chilenos
     * @throws IllegalArgumentException si un atributo no cumple las reglas indicadas
     */
    protected ServicioTuristico(String nombre, double duracionHoras, int precio) {
        setNombre(nombre);
        setDuracionHoras(duracionHoras);
        setPrecio(precio);
    }

    public String getNombre() {
        return nombre;
    }
    /**
     * Establece el nombre obligatorio sin recortar el texto.
     *
     * @param nombre nuevo valor del atributo
     * @throws cl.duoc.llanquihuetour.exceptions.CampoVacioException si el texto es nulo o está en blanco
     */
    public void setNombre(String nombre) {
        this.nombre = Validador.validarTexto(nombre, "Nombre");
    }

    public double getDuracionHoras() {
        return duracionHoras;
    }
    /**
     * Establece una duración finita y estrictamente positiva.
     *
     * @param duracionHoras nuevo valor del atributo
     * @throws IllegalArgumentException si el valor no es finito o es menor o igual que cero
     */
    public void setDuracionHoras(double duracionHoras) {
        this.duracionHoras = Validador.validarPositivo(duracionHoras, "Duracion Horas");
    }

    public int getPrecio() {
        return precio;
    }
    /**
     * Establece un precio entero positivo en pesos chilenos.
     *
     * @param precio nuevo valor del atributo
     * @throws IllegalArgumentException si el precio es menor o igual que cero
     */
    public void setPrecio(int precio) {
        this.precio = Validador.validarPositivo(precio, "Precio");
    }

    /**
     * Formatea los datos comunes con precio en moneda chilena y color ANSI verde.
     * La duración utiliza dos decimales y el locale predeterminado de la JVM.
     *
     * @return ficha común con un salto de línea final
     */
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
