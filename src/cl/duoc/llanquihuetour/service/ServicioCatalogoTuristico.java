package cl.duoc.llanquihuetour.service;

import cl.duoc.llanquihuetour.model.ServicioTuristico;
import cl.duoc.llanquihuetour.model.TipoServicio;
import cl.duoc.llanquihuetour.utils.Validador;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/**
 * Consulta el catálogo en memoria sin modificar la lista de origen.
 * Los resultados conservan el orden original y las referencias a los mismos servicios.
 */
public class ServicioCatalogoTuristico {

    /**
     * Busca coincidencias parciales sin distinguir mayúsculas.
     * Normaliza el criterio con {@link String#strip()} y {@link Locale#ROOT}.
     *
     * @param servicios lista no nula de servicios no nulos
     * @param nombre    criterio no nulo ni en blanco
     * @return nueva lista de coincidencias; puede estar vacía
     * @throws cl.duoc.llanquihuetour.exceptions.CampoVacioException si el criterio es nulo o está en blanco
     * @throws NullPointerException                                  si la lista o alguno de sus elementos es nulo
     */
    public List<ServicioTuristico> buscarPorNombre(List<ServicioTuristico> servicios, String nombre) {
        String criterio = Validador.validarTexto(nombre, "Nombre").strip().toLowerCase(Locale.ROOT);

        List<ServicioTuristico> resultados = new ArrayList<>();

        for (ServicioTuristico servicio : servicios) {
            if (servicio.getNombre().toLowerCase(Locale.ROOT).contains(criterio)) {
                resultados.add(servicio);
            }
        }

        return resultados;
    }

    /**
     * Filtra los servicios mediante su categoría, utilizando el comportamiento
     * polimórfico definido por {@link ServicioTuristico#getTipo()}.
     * La lista y sus elementos deben ser no nulos.
     *
     * @param servicios lista no nula de servicios no nulos que se recorrerá sin modificarla
     * @param categoria tipo de servicio turístico no nulo
     * @return nueva lista de coincidencias, con el orden y las referencias originales
     * @throws NullPointerException si la lista, la categoría o algún elemento de la lista es nulo
     */
    public List<ServicioTuristico> filtrarPorCategoria(List<ServicioTuristico> servicios, TipoServicio categoria) {
        Objects.requireNonNull(servicios, "La lista de servicios es requerida");
        Objects.requireNonNull(categoria, "La categoría es requerida");

        List<ServicioTuristico> resultados = new ArrayList<>();

        for (ServicioTuristico servicio : servicios) {
            if (servicio.getTipo() == categoria) {
                resultados.add(servicio);
            }
        }

        return resultados;
    }
}
