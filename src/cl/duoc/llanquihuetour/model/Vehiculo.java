package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.utils.Validador;
import cl.duoc.llanquihuetour.exceptions.CampoVacioException;

/**
 * Representa un vehículo de transporte de la agencia turística.
 * <p>
 * Gestiona su identificación, capacidad de pasajeros y disponibilidad,
 * e implementa {@link Registrable} para proporcionar un resumen descriptivo.
 */
public class Vehiculo implements Registrable {
    private String patente;
    private String marca;
    private String modelo;
    private int capacidadPasajeros;
    private boolean disponible;

    /**
     * Inicializa un vehículo aplicando las reglas de validación.
     *
     * @param patente            patente obligatoria del vehículo
     * @param marca              marca obligatoria
     * @param modelo             modelo obligatorio
     * @param capacidadPasajeros capacidad de pasajeros mayor que cero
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
     * Establece la patente del vehículo.
     *
     * @param patente patente obligatoria del vehículo
     * @throws CampoVacioException si la patente es nula,
     *                             está vacía o contiene solo espacios
     */
    public final void setPatente(String patente) {
        this.patente = Validador.validarTexto(patente, "Patente");
    }

    public String getMarca() {
        return marca;
    }

    /**
     * Establece la marca del vehículo.
     *
     * @param marca marca obligatoria del vehículo
     * @throws CampoVacioException si la marca es nula,
     *                             está vacía o contiene solo espacios
     */
    public final void setMarca(String marca) {
        this.marca = Validador.validarTexto(marca, "Marca");
    }

    public String getModelo() {
        return modelo;
    }

    /**
     * Establece el modelo del vehículo.
     *
     * @param modelo modelo obligatorio del vehículo
     * @throws CampoVacioException si el modelo es nulo,
     *                             está vacío o contiene solo espacios
     */
    public final void setModelo(String modelo) {
        this.modelo = Validador.validarTexto(modelo, "Modelo");
    }

    public int getCapacidadPasajeros() {
        return capacidadPasajeros;
    }

    /**
     * Establece la capacidad de pasajeros del vehículo.
     *
     * @param capacidadPasajeros capacidad mayor que cero
     * @throws IllegalArgumentException si la capacidad no es positiva
     */
    public final void setCapacidadPasajeros(int capacidadPasajeros) {
        this.capacidadPasajeros = Validador.validarPositivo(capacidadPasajeros, "Capacidad de pasajeros");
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
}
