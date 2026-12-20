package cl.duoc.llanquihuetour.ui;

import cl.duoc.llanquihuetour.model.Empleado;
import cl.duoc.llanquihuetour.service.ServicioEmpleados;

import java.util.List;
import java.util.Objects;


/**
 * Presenta consultas de empleados y devuelve el control al menú principal al elegir cero.
 */
public final class MenuEmpleados {

    private final LectorConsola lector;
    private final ServicioEmpleados servicioEmpleados;
    private final List<Empleado> empleados;

    /**
     * Recibe las dependencias utilizadas durante toda la sesión del menú.
     *
     * @param lector            lector compartido
     * @param servicioEmpleados servicio de consultas
     * @param empleados         lista de empleados compartida, sin copia
     * @throws NullPointerException si alguna dependencia es nula
     */
    public MenuEmpleados(LectorConsola lector, ServicioEmpleados servicioEmpleados, List<Empleado> empleados) {
        this.lector = Objects.requireNonNull(lector);
        this.servicioEmpleados = Objects.requireNonNull(servicioEmpleados);
        this.empleados = Objects.requireNonNull(empleados);
    }

    private void mostrarOpciones() {
        Consola.imprimirTitulo("GESTIÓN DE EMPLEADOS");
        Consola.imprimirSaltoLinea();

        Consola.imprimir("1. Resumen de empleados");
        Consola.imprimir("2. Listar empleados");
        Consola.imprimir("3. Buscar por nombre");
        Consola.imprimir("4. Filtrar por estado");
        Consola.imprimir("5. Buscar por ciudad");

        Consola.imprimirSaltoLinea();
        Consola.imprimir("0. Volver al menú principal");
        Consola.imprimirSaltoLinea();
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

            int opcion = lector.leerOpcion("Seleccione una opción: ", 0, 5);

            switch (opcion) {
                case 1 -> mostrarResumen();
                case 2 -> listarEmpleados();
                case 3 -> buscarPorNombre();
                case 4 -> filtrarPorEstado();
                case 5 -> buscarPorCiudad();
                case 0 -> {
                    return;
                }
            }
        }
    }

    private void mostrarResumen() {
        int total = empleados.size();
        int empleadosActivos = servicioEmpleados.contarEmpleadosActivos(empleados);
        int empleadosInactivos = total - empleadosActivos;

        Consola.imprimirTitulo("RESUMEN DE EMPLEADOS");
        Consola.imprimir("Total de empleados: %d".formatted(total));
        Consola.imprimirExito("Empleados activos: %d".formatted(empleadosActivos));
        Consola.imprimirAdvertencia("Empleados inactivos: %d".formatted(empleadosInactivos));
        Consola.imprimirSaltoLinea();
    }

    private void imprimirEmpleados(List<Empleado> resultados) {
        if (resultados.isEmpty()) {
            Consola.imprimirAdvertencia("No se encontraron empleados.");
            return;
        }
        resultados.forEach(empleado -> Consola.imprimir(empleado.mostrarResumen()));
        Consola.imprimirSaltoLinea();
    }

    private void listarEmpleados() {
        Consola.imprimirTitulo("LISTA DE EMPLEADOS");
        imprimirEmpleados(empleados);
    }

    private void buscarPorNombre() {
        Consola.imprimirTitulo("BUSCAR POR NOMBRE");
        String nombre = lector.leerTexto("Ingrese el nombre del empleado: ");

        List<Empleado> resultados = servicioEmpleados.buscarPorNombre(empleados, nombre);

        imprimirEmpleados(resultados);
    }

    private void filtrarPorEstado() {
        Consola.imprimirTitulo("FILTRAR POR ESTADO");
        Consola.imprimirSaltoLinea();

        Consola.imprimir("1. Empleados activos");
        Consola.imprimir("2. Empleados inactivos");
        Consola.imprimir("0. Volver");

        int opcion = lector.leerOpcion("Seleccione una opción: ", 0, 2);
        if (opcion == 0) {
            return;
        }
        boolean activo = opcion == 1;
        List<Empleado> resultados = servicioEmpleados.filtrarPorEstado(empleados, activo);

        imprimirEmpleados(resultados);
    }

    private void buscarPorCiudad() {
        Consola.imprimirTitulo("BUSCAR POR CIUDAD");
        String ciudad = lector.leerTexto("Ingrese la ciudad del empleado a buscar: ");

        List<Empleado> resultados = servicioEmpleados.buscarPorCiudad(empleados, ciudad);

        imprimirEmpleados(resultados);
    }
}