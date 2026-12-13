package cl.duoc.llanquihuetour.service;

import cl.duoc.llanquihuetour.model.Empleado;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Consulta empleados en memoria sin modificar la lista de origen.
 * Las listas recibidas y sus elementos deben ser no nulos; los resultados conservan
 * el orden original y las referencias a los mismos empleados.
 */
public class ServicioEmpleados {
    /**
     * Cuenta los empleados cuyo estado es activo.
     *
     * @param empleados lista no nula de empleados no nulos
     * @return cantidad de empleados activos
     * @throws NullPointerException si la lista o alguno de sus elementos es nulo
     */
    public int contarEmpleadosActivos(List<Empleado> empleados) {
        return filtrarPorEstado(empleados, true).size();
    }

    /**
     * Busca coincidencias parciales en el nombre.
     * Recorta el criterio con {@link String#trim()} e ignora mayúsculas con {@link Locale#ROOT}.
     *
     * @param empleados lista no nula de empleados no nulos
     * @param nombre    criterio no nulo ni en blanco
     * @return nueva lista de coincidencias, vacía si no hay resultados
     * @throws IllegalArgumentException si el criterio es nulo o está en blanco
     * @throws NullPointerException     si la lista o alguno de sus elementos es nulo
     */
    public List<Empleado> buscarPorNombre(List<Empleado> empleados, String nombre) {
        List<Empleado> resultados = new ArrayList<>();

        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre de búsqueda no puede estar vacío.");
        }

        String criterio = nombre.trim().toLowerCase(Locale.ROOT);

        for (Empleado empleado : empleados) {
            if (empleado.getNombreCompleto().toLowerCase(Locale.ROOT).contains(criterio)) {
                resultados.add(empleado);
            }
        }

        return resultados;
    }

    /**
     * Selecciona empleados cuyo estado coincide con el solicitado.
     *
     * @param empleados lista no nula de empleados no nulos
     * @param activo    {@code true} para activos y {@code false} para inactivos
     * @return nueva lista de coincidencias; puede estar vacía
     * @throws NullPointerException si la lista o alguno de sus elementos es nulo
     */
    public List<Empleado> filtrarPorEstado(List<Empleado> empleados, boolean activo) {
        List<Empleado> resultados = new ArrayList<>();

        for (Empleado empleado : empleados) {
            if (empleado.isActivo() == activo) {
                resultados.add(empleado);
            }
        }

        return resultados;
    }

    /**
     * Busca coincidencias parciales en el ciudad de la dirección.
     * Recorta el criterio con {@link String#trim()} e ignora mayúsculas con {@link Locale#ROOT}.
     *
     * @param empleados lista no nula de empleados no nulos
     * @param ciudad    criterio no nulo ni en blanco
     * @return nueva lista de coincidencias, vacía si no hay resultados
     * @throws IllegalArgumentException si el criterio es nulo o está en blanco
     * @throws NullPointerException     si la lista o alguno de sus elementos es nulo
     */
    public List<Empleado> buscarPorCiudad(List<Empleado> empleados, String ciudad) {
        if (ciudad == null || ciudad.isBlank()) {
            throw new IllegalArgumentException("La ciudad de búsqueda no puede estar vacía.");
        }

        String criterio = ciudad.trim().toLowerCase(Locale.ROOT);
        List<Empleado> resultados = new ArrayList<>();

        for (Empleado empleado : empleados) {
            String ciudadEmpleado = empleado.getDireccion().getCiudad();

            if (ciudadEmpleado.toLowerCase(Locale.ROOT).contains(criterio)) {
                resultados.add(empleado);
            }
        }

        return resultados;
    }
}
