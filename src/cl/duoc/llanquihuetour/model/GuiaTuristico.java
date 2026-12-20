package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.utils.Validador;

import java.time.LocalDate;
import java.util.List;


/**
 * Especializa un empleado de la agencia turística con información
 * sobre su especialidad, idiomas y años de experiencia.
 * <p>
 * Implementa el contrato {@link Registrable} para proporcionar
 * un resumen descriptivo de su información.
 */
public class GuiaTuristico extends Empleado implements Registrable {
    private String especialidad;
    private List<String> idiomas;
    private int aniosExperiencia;

    /**
     * Inicializa un guía turístico con sus datos personales,
     * laborales y profesionales, aplicando las reglas de validación.
     *
     * @param nombreCompleto   nombre obligatorio del guía de hasta 50 caracteres
     * @param email            correo obligatorio de hasta 50 caracteres que contenga {@code @}
     * @param telefono         teléfono obligatorio de hasta 9 dígitos
     * @param direccion        dirección no nula
     * @param fechaIngreso     fecha de ingreso válida y no futura
     * @param activo           estado inicial del guía
     * @param especialidad     especialidad turística obligatoria de hasta 50 caracteres
     * @param idiomas          lista no vacía de idiomas válidos, hasta 50 caracteres contando las comas
     * @param aniosExperiencia años de experiencia no negativos
     * @throws IllegalArgumentException si algún atributo no cumple
     *                                  las reglas de validación
     */
    public GuiaTuristico(String nombreCompleto, String email, String telefono, Direccion direccion, LocalDate fechaIngreso, boolean activo, String especialidad, List<String> idiomas, int aniosExperiencia) {
        super(nombreCompleto, email, telefono, direccion, fechaIngreso, activo);
        setEspecialidad(especialidad);
        setIdiomas(idiomas);
        setAniosExperiencia(aniosExperiencia);
    }

    public String getEspecialidad() {
        return especialidad;
    }

    /**
     * Establece la especialidad del guía.
     *
     * @param especialidad texto obligatorio de hasta 50 caracteres
     * @throws cl.duoc.llanquihuetour.exceptions.CampoVacioException Si no tiene un valor válido.
     * @throws IllegalArgumentException                              si supera los 50 caracteres
     */
    public final void setEspecialidad(String especialidad) {
        this.especialidad = Validador.validarTexto(especialidad, "Especialidad", Validador.LONGITUD_MAXIMA_TEXTO);
    }

    public List<String> getIdiomas() {
        return idiomas;
    }

    /**
     * Establece los idiomas del guía mediante una copia inmodificable.
     * La lista completa, unida por comas sin espacios añadidos, admite hasta 50 caracteres.
     *
     * @param idiomas lista no vacía de idiomas válidos, hasta 50 caracteres contando las comas
     * @throws IllegalArgumentException si la lista es nula,
     *                                  está vacía, contiene idiomas inválidos o supera la longitud máxima
     */
    public final void setIdiomas(List<String> idiomas) {
        this.idiomas = validarIdiomas(idiomas);
    }

    /**
     * Valida los idiomas y devuelve una copia no modificable.
     */
    public static List<String> validarIdiomas(List<String> idiomas) {
        if (idiomas == null || idiomas.isEmpty()) {
            throw new IllegalArgumentException("Debe ingresar al menos un idioma para el guía turístico");
        }

        idiomas.forEach(idioma -> Validador.validarTexto(idioma, "Idioma"));

        Validador.validarTexto(String.join(",", idiomas), "Idiomas", Validador.LONGITUD_MAXIMA_TEXTO);
        return List.copyOf(idiomas);
    }

    public int getAniosExperiencia() {
        return aniosExperiencia;
    }

    /**
     * Establece los años de experiencia del guía.
     *
     * @param aniosExperiencia número debe ser igual o mayor a cero.
     * @throws IllegalArgumentException si los años son negativos.
     */

    public final void setAniosExperiencia(int aniosExperiencia) {
        if (aniosExperiencia < 0) {
            throw new IllegalArgumentException("Los años de experiencia no pueden ser negativos");
        }
        this.aniosExperiencia = aniosExperiencia;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String mostrarResumen() {
        return """
                Guía turístico:
                    Nombre: %s
                    Especialidad: %s
                    Idiomas: %s
                    Años de experiencia: %d
                    Estado: %s
                """.formatted(getNombreCompleto(), especialidad, String.join(", ", idiomas), aniosExperiencia, isActivo() ? "Activo" : "Inactivo");
    }

    @Override
    public String toString() {
        return "GuiaTuristico{super=%s, especialidad='%s', idiomas=%s, aniosExperiencia=%d}"
                .formatted(super.toString(), especialidad, idiomas, aniosExperiencia);
    }
}
