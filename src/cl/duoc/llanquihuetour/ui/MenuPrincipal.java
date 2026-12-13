package cl.duoc.llanquihuetour.ui;

import java.util.Objects;

/**
 * Coordina la navegación entre empleados y servicios turísticos y la salida de la sesión.
 */
public final class MenuPrincipal {

    private final LectorConsola lector;
    private final MenuEmpleados menuEmpleados;
    private final MenuServicios menuServicios;

    /**
     * Recibe las dependencias utilizadas durante toda la sesión del menú.
     *
     * @param lector        lector compartido
     * @param menuEmpleados menú de consultas de empleados
     * @param menuServicios menú de consultas turísticas
     * @throws NullPointerException si alguna dependencia es nula
     */
    public MenuPrincipal(LectorConsola lector, MenuEmpleados menuEmpleados, MenuServicios menuServicios) {
        this.lector = Objects.requireNonNull(lector);
        this.menuEmpleados = Objects.requireNonNull(menuEmpleados);
        this.menuServicios = Objects.requireNonNull(menuServicios);
    }

    private void mostrarOpciones() {
        Consola.imprimirTitulo("BIENVENIDO A LLANQUIHUE TOUR");
        Consola.imprimirSaltoLinea();

        Consola.imprimir("1. Gestión de empleados");
        Consola.imprimir("2. Servicios turísticos");

        Consola.imprimirSaltoLinea();
        Consola.imprimir("0. Salir");
        Consola.imprimirSeparador();
    }

    /**
     * Mantiene el menú activo hasta seleccionar cero, mostrando la despedida.
     *
     * @throws cl.duoc.llanquihuetour.exceptions.FinEntradaException si se agota la entrada normalmente
     * @throws java.io.UncheckedIOException                          si falla la lectura de consola
     */
    public void mostrar() {
        while (true) {
            mostrarOpciones();

            int opcion = lector.leerOpcion("Seleccione una opción: ", 0, 2);

            switch (opcion) {
                case 1 -> menuEmpleados.mostrar();
                case 2 -> menuServicios.mostrar();
                case 0 -> {
                    Consola.imprimirExito("Gracias por utilizar Llanquihue Tour.");
                    return;
                }
            }
        }
    }
}