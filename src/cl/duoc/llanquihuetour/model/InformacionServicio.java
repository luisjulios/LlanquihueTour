package cl.duoc.llanquihuetour.model;

import java.util.List;
import java.util.Objects;

/**
 * Contiene los datos comunes y específicos de un servicio turístico,
 * independientemente de su presentación.
 * <p>
 * Los componentes de referencia no admiten valores nulos.
 * Los valores numéricos deben proceder de un modelo previamente validado.
 * La colección de atributos específicos es inmutable.
 *
 * @param tipo                 categoría del servicio turístico
 * @param nombre               nombre del servicio
 * @param duracionHoras        duración del servicio en horas
 * @param precio               precio del servicio en pesos chilenos
 * @param atributosEspecificos colección de atributos propios del servicio
 */
public record InformacionServicio(TipoServicio tipo, String nombre, double duracionHoras, int precio,
                                  List<AtributoServicio> atributosEspecificos) {
    /**
     * Verifica los componentes de referencia y garantiza
     * la inmutabilidad de la colección de atributos específicos.
     *
     * @throws NullPointerException si algún componente de referencia
     *                              o elemento de la colección es nulo
     */
    public InformacionServicio {
        Objects.requireNonNull(tipo, "El tipo es requerido");
        Objects.requireNonNull(nombre, "El nombre es requerido");
        Objects.requireNonNull(atributosEspecificos, "Los atributos específicos son requeridos");

        atributosEspecificos = List.copyOf(atributosEspecificos);
    }
}