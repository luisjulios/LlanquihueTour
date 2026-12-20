package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.utils.Validador;
import cl.duoc.llanquihuetour.exceptions.CampoVacioException;

import java.util.Locale;

/**
 * Representa un vehículo de transporte de la agencia turística.
 * <p>
 * Gestiona su identificación, capacidad de pasajeros y disponibilidad,
 * e implementa {@link Registrable} para proporcionar un resumen descriptivo.
 */
public class Vehiculo implements Registrable {
    public static final int CAPACIDAD_MINIMA = 1;
    public static final int CAPACIDAD_MAXIMA = 100;

    public static final int LONGITUD_MAXIMA_PATENTE = 8;
    public static final String PATRON_CARACTERES_PATENTE = "[A-Za-z0-9]+";
    private static final String PATRON_PATENTE = "[A-Z0-9]{5," + LONGITUD_MAXIMA_PATENTE + "}";

    private String patente;
    private String marca;
    private String modelo;
    private int capacidadPasajeros;
    private boolean disponible;

    /**
     * Inicializa un vehículo aplicando las reglas de validación.
     *
     * @param patente            patente de entre 5 y 8 caracteres alfanuméricos
     * @param marca              marca obligatoria de hasta 50 caracteres
     * @param modelo             modelo obligatorio de hasta 50 caracteres
     * @param capacidadPasajeros capacidad entre 1 y 100 pasajeros
     * @param disponible         estado inicial de disponibilidad
     * @throws IllegalArgumentException si algún atributo no cumple
     *                                  las reglas de validación
     */
    public Vehiculo(String patente, String marca, String modelo, int capacidadPasajeros, boolean disponible) {
        setPatente(patente);
        setMarca(marca);
        setModelo(modelo);
        setCapacidadPasajeros(capacidadPasajeros);
        setDisponible(disponible);
    }

    public String getPatente() {
        return patente;
    }

    /**
     * Valida y normaliza la patente del vehículo a mayúsculas.
     *
     * @param patente patente de entre 5 y 8 caracteres alfanuméricos
     * @throws CampoVacioException      si la patente es nula,
     *                                  está vacía o contiene solo espacios
     * @throws IllegalArgumentException si el formato de la patente es inválido
     */
    public final void setPatente(String patente) {
        this.patente = validarPatente(patente);
    }

    /**
     * Valida la patente y la normaliza a mayúsculas.
     */
    public static String validarPatente(String patente) {
        String patenteNormalizada = Validador.validarTexto(patente, "patente")
                .strip()
                .toUpperCase(Locale.ROOT);

        if (!patenteNormalizada.matches(PATRON_PATENTE)) {
            throw new IllegalArgumentException(
                    "La patente debe contener entre 5 y 8 caracteres alfanuméricos."
            );
        }

        return patenteNormalizada;
    }

    public String getMarca() {
        return marca;
    }

    /**
     * Establece la marca del vehículo.
     *
     * @param marca marca obligatoria de hasta 50 caracteres
     * @throws CampoVacioException      si la marca es nula,
     *                                  está vacía o contiene solo espacios
     * @throws IllegalArgumentException si supera la longitud máxima permitida
     */
    public final void setMarca(String marca) {
        this.marca = validarDescripcion(marca, "marca");
    }

    public String getModelo() {
        return modelo;
    }

    /**
     * Establece el modelo del vehículo.
     *
     * @param modelo modelo obligatorio de hasta 50 caracteres
     * @throws CampoVacioException      si el modelo es nulo,
     *                                  está vacío o contiene solo espacios
     * @throws IllegalArgumentException si supera la longitud máxima permitida
     */
    public final void setModelo(String modelo) {
        this.modelo = validarDescripcion(modelo, "modelo");
    }

    public int getCapacidadPasajeros() {
        return capacidadPasajeros;
    }

    /**
     * Establece la capacidad de pasajeros del vehículo.
     *
     * @param capacidadPasajeros capacidad entre {@link #CAPACIDAD_MINIMA}
     *                           y {@link #CAPACIDAD_MAXIMA}
     * @throws IllegalArgumentException si la capacidad está fuera del rango permitido
     */
    public final void setCapacidadPasajeros(int capacidadPasajeros) {
        if (capacidadPasajeros < CAPACIDAD_MINIMA || capacidadPasajeros > CAPACIDAD_MAXIMA) {
            throw new IllegalArgumentException(
                    "La capacidad de pasajeros debe estar entre "
                            + CAPACIDAD_MINIMA + " y " + CAPACIDAD_MAXIMA + "."
            );
        }

        this.capacidadPasajeros = capacidadPasajeros;
    }

    public boolean isDisponible() {
        return disponible;
    }

    /**
     * Actualiza el estado de disponibilidad del vehículo.
     *
     * @param disponible true si está disponible, false en caso contrario
     */
    public final void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    private String validarDescripcion(String valor, String campo) {
        String texto = Validador.validarTexto(valor, campo).strip();

        return Validador.validarTexto(texto, campo, Validador.LONGITUD_MAXIMA_TEXTO);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String mostrarResumen() {
        return """
                Vehículo:
                    Patente: %s
                    Marca: %s
                    Modelo: %s
                    Capacidad: %d pasajeros
                    Estado: %s
                """.formatted(patente, marca, modelo, capacidadPasajeros, disponible ? "Disponible" : "No disponible");
    }

    @Override
    public String toString() {
        return "Vehiculo{patente='%s', marca='%s', modelo='%s', capacidadPasajeros=%d, disponible=%b}"
                .formatted(patente, marca, modelo, capacidadPasajeros, disponible);
    }
}
