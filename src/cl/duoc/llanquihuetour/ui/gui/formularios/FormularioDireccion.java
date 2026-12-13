package cl.duoc.llanquihuetour.ui.gui.formularios;

import cl.duoc.llanquihuetour.model.Direccion;
import cl.duoc.llanquihuetour.ui.gui.componentes.CampoFormulario;
import cl.duoc.llanquihuetour.ui.gui.tema.TemaVisual;
import cl.duoc.llanquihuetour.utils.Validador;

import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.GridLayout;
import java.io.Serial;

/**
 * Captura una dirección reutilizable y delega sus validaciones al modelo.
 * El número del domicilio admite hasta seis dígitos y conserva sus ceros iniciales.
 */
public final class FormularioDireccion extends JPanel {

    @Serial
    private static final long serialVersionUID = 1L;

    private final JTextField campoCalle = new JTextField();
    private final JTextField campoNumero = new JTextField();
    private final JTextField campoCiudad = new JTextField();
    private final JTextField campoRegion = new JTextField();

    private JTextField campoInvalido;

    /**
     * Construye los campos de dirección distribuidos en dos columnas.
     */
    public FormularioDireccion() {
        setLayout(new GridLayout(2, 2, TemaVisual.ESPACIO_LG, TemaVisual.ESPACIO_LG));
        setOpaque(false);

        add(new CampoFormulario("Calle", campoCalle, Validador.LONGITUD_MAXIMA_TEXTO));
        add(new CampoFormulario("Número", campoNumero, Direccion.LONGITUD_MAXIMA_NUMERO, Validador.PATRON_DIGITOS));
        add(new CampoFormulario("Ciudad", campoCiudad, Validador.LONGITUD_MAXIMA_TEXTO));
        add(new CampoFormulario("Región", campoRegion, Validador.LONGITUD_MAXIMA_TEXTO));
    }

    /**
     * Construye una dirección a partir de los datos introducidos.
     *
     * @return dirección validada por el modelo
     * @throws IllegalArgumentException si algún campo está vacío, excede su límite o el número contiene otros caracteres
     */
    public Direccion obtenerDireccion() {
        campoInvalido = campoCalle;
        String calle = Validador.validarTexto(campoCalle.getText().strip(), "calle", Validador.LONGITUD_MAXIMA_TEXTO);
        campoInvalido = campoNumero;
        String numero = Validador.validarDigitos(campoNumero.getText().strip(), "número de domicilio", Direccion.LONGITUD_MAXIMA_NUMERO);
        campoInvalido = campoCiudad;
        String ciudad = Validador.validarTexto(campoCiudad.getText().strip(), "ciudad", Validador.LONGITUD_MAXIMA_TEXTO);
        campoInvalido = campoRegion;
        String region = Validador.validarTexto(campoRegion.getText().strip(), "región", Validador.LONGITUD_MAXIMA_TEXTO);
        Direccion direccion = new Direccion(calle, numero, ciudad, region);
        campoInvalido = null;
        return direccion;
    }

    /** Devuelve el campo que falló en la última lectura de la dirección. */
    public JTextField obtenerCampoInvalido() {
        return campoInvalido;
    }

    /**
     * Restablece todos los campos de dirección.
     */
    public void limpiarFormulario() {
        campoCalle.setText("");
        campoNumero.setText("");
        campoCiudad.setText("");
        campoRegion.setText("");
    }
}
