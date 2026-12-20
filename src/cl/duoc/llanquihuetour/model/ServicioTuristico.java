package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.utils.Validador;

/**
 * Base abstracta de los servicios turísticos con nombre, duración y precio en pesos chilenos.
 * Centraliza las validaciones y define el comportamiento común de las subclases.
 */
public abstract class ServicioTuristico {
    private String nombre;
    private double duracionHoras;
    private int precio;

    /**
     * Inicializa los atributos y aplica sus reglas de validación.
     *
     * @param nombre        nombre obligatorio del servicio
     * @param duracionHoras duración finita y mayor que cero, en horas
     * @param precio        precio entero por participante, mayor que cero, en pesos chilenos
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
    public final void setNombre(String nombre) {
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
    public final void setDuracionHoras(double duracionHoras) {
        this.duracionHoras = Validador.validarPositivo(duracionHoras, "Duracion Horas");
    }

    public int getPrecio() {
        return precio;
    }

    /**
     * Establece un precio entero positivo en pesos chilenos.
     *
     * @param precio precio entero por participante, mayor que cero, en pesos chilenos
     * @throws IllegalArgumentException si el precio es menor o igual que cero
     */
    public final void setPrecio(int precio) {
        this.precio = Validador.validarPositivo(precio, "Precio");
    }

    /**
     * Retorna el tipo de servicio turístico.
     *
     * @return categoría del servicio definida en TipoServicio
     */
    public abstract TipoServicio getTipo();

    /**
     * Retorna los datos comunes y específicos del servicio.
     *
     * @return información estructurada del servicio turístico
     */
    public abstract InformacionServicio obtenerInformacion();

    /**
     * Retorna una representación textual de los atributos comunes.
     *
     * @return información común del servicio en texto plano
     */
    @Override
    public String toString() {
        return "ServicioTuristico{nombre='%s', duracionHoras=%s, precio=%d}"
                .formatted(nombre, duracionHoras, precio);
    }
}