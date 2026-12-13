package cl.duoc.llanquihuetour.ui;

import cl.duoc.llanquihuetour.model.ServicioTuristico;
import cl.duoc.llanquihuetour.model.TipoServicio;
import cl.duoc.llanquihuetour.service.ServicioCatalogoTuristico;

import java.util.List;
import java.util.Objects;

/**
 * Presenta las consultas del catálogo y muestra los servicios turísticos
 * mediante invocaciones polimórficas y su presentador de consola.
 */
public final class MenuServicios {

    private final LectorConsola lector;
    private final ServicioCatalogoTuristico servicioCatalogoTuristico;
    private final List<ServicioTuristico> servicios;

    /**
     * Recibe las dependencias utilizadas durante toda la sesión del menú.
     *
     * @param lector                    lector compartido
     * @param servicioCatalogoTuristico servicio de consultas
     * @param servicios                 lista del catálogo compartida, sin copia
     * @throws NullPointerException si alguna dependencia es nula
     */
    public MenuServicios(LectorConsola lector, ServicioCatalogoTuristico servicioCatalogoTuristico, List<ServicioTuristico> servicios) {
        this.lector = Objects.requireNonNull(lector);
        this.servicioCatalogoTuristico = Objects.requireNonNull(servicioCatalogoTuristico);
        this.servicios = Objects.requireNonNull(servicios);
    }

    private void mostrarOpciones() {
        Consola.imprimirTitulo("SERVICIOS TURÍSTICOS");
        Consola.imprimirSaltoLinea();

        Consola.imprimir("1. Listar servicios turísticos");
        Consola.imprimir("2. Buscar por nombre");
        Consola.imprimir("3. Filtrar por categoría");

        Consola.imprimirSaltoLinea();
        Consola.imprimir("0. Volver al menú principal");
        Consola.imprimirSeparador();
    }

    /**
     * Mantiene el menú activo hasta seleccionar cero y devuelve el control al menú principal.
     *
     * @throws cl.duoc.llanquihuetour.exceptions.FinEntradaException si se agota la entrada normalmente
     * @throws java.io.UncheckedIOException                          si falla la lectura de consola
     */
    public void mostrar() {
        while (true) {
            mostrarOpciones();

            int opcion = lector.leerOpcion("Seleccione una opción: ", 0, 3);

            switch (opcion) {
                case 1 -> listarServicios();
                case 2 -> buscarPorNombre();
                case 3 -> filtrarPorCategoria();
                case 0 -> {
                    return;
                }
            }
        }
    }

    private void imprimirServicios(List<ServicioTuristico> resultados) {
        if (resultados.isEmpty()) {
            Consola.imprimirAdvertencia("No se encontraron servicios turísticos.");
            return;
        }

        for (ServicioTuristico servicio : resultados) {
            PresentadorServicioTuristico.mostrar(servicio.obtenerInformacion());
        }

        Consola.imprimirSaltoLinea();
    }

    private void listarServicios() {
        Consola.imprimirTitulo("LISTADO DE SERVICIOS TURÍSTICOS");
        imprimirServicios(servicios);
    }

    private void buscarPorNombre() {
        Consola.imprimirTitulo("BUSCAR POR NOMBRE");

        String nombre = lector.leerTexto("Ingrese el nombre del servicio turístico: ");
        List<ServicioTuristico> resultados = servicioCatalogoTuristico.buscarPorNombre(servicios, nombre);

        imprimirServicios(resultados);
    }

    private void filtrarPorCategoria() {
        Consola.imprimirTitulo("FILTRAR POR CATEGORÍA");

        TipoServicio[] categorias = TipoServicio.values();

        for (int i = 0; i < categorias.length; i++) {
            TipoServicio categoria = categorias[i];

            String opcion = "%d. %s".formatted(i + 1, categoria.getEtiqueta());
            String color = PresentadorServicioTuristico.obtenerColor(categoria);

            Consola.imprimir(opcion, color);
        }

        Consola.imprimirSaltoLinea();
        Consola.imprimir("0. Volver");
        Consola.imprimirSeparador();

        int opcion = lector.leerOpcion("Seleccione una opción: ", 0, categorias.length);

        if (opcion == 0) {
            return;
        }

        TipoServicio categoria = categorias[opcion - 1];

        List<ServicioTuristico> resultados = servicioCatalogoTuristico.filtrarPorCategoria(servicios, categoria);

        imprimirServicios(resultados);
    }
}