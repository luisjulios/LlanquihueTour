package cl.duoc.llanquihuetour.model;

import java.util.Objects;

/**
 * Contiene los datos comunes y específicos de un servicio turístico,
 * independientemente de su presentación.
 *
 * Los componentes de texto no admiten valores nulos.
 * Los valores numéricos deben proceder de un modelo previamente validado.
 */
public record InformacionServicio(
        String tipo,
        String nombre,
        double duracionHoras,
        int precio,
        String atributoEspecifico,
        String valorEspecifico
) {
    /**
     * Verifica que los componentes de texto no sean nulos.
     *
     * @throws NullPointerException si algún componente de texto es nulo
     */
    public InformacionServicio {
        Objects.requireNonNull(tipo, "El tipo es requerido");
        Objects.requireNonNull(nombre, "El nombre es requerido");
        Objects.requireNonNull(atributoEspecifico, "El atributo específico es requerido");
        Objects.requireNonNull(valorEspecifico, "El valor específico es requerido");
    }
}