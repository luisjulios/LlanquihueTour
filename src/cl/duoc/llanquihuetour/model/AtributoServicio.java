package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.utils.Validador;

/**
 * Representa un atributo específico de un servicio turístico
 * mediante su nombre y valor textual.
 *
 * @param nombre nombre descriptivo del atributo
 * @param valor representación textual del valor
 */
public record AtributoServicio(
        String nombre,
        String valor
) {
    /**
     * Valida los componentes del atributo específico.
     *
     * @throws cl.duoc.llanquihuetour.exceptions.CampoVacioException
     * si algún componente es nulo o está en blanco
     */
    public AtributoServicio {
        nombre = Validador.validarTexto(nombre, "Nombre del atributo");
        valor = Validador.validarTexto(valor, "Valor del atributo");
    }
}