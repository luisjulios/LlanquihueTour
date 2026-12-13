package cl.duoc.llanquihuetour.ui.gui.tema;

import java.awt.Color;
import java.awt.Font;

/**
 * Centraliza los elementos del sistema de diseño de la interfaz
 * gráfica de LlanquihueTour.
 * Define constantes reutilizables de colores, tipografías,
 * espaciados y dimensiones para mantener la consistencia visual
 * de los componentes gráficos.
 */
public final class TemaVisual {
    //COLORES
    public static final Color PRIMARIO = Color.decode("#2878D4");
    public static final Color PRIMARIO_CLARO = Color.decode("#E8F0FA");
    public static final Color SECUNDARIO = Color.decode("#142B49");
    public static final Color SECUNDARIO_HOVER = Color.decode("#243E5E");
    public static final Color FONDO = Color.decode("#F4F6FA");
    public static final Color SUPERFICIE = Color.decode("#FFFFFF");
    public static final Color BORDE = Color.decode("#DCE3ED");
    public static final Color TEXTO = Color.decode("#172B4D");
    public static final Color TEXTO_SECUNDARIO = Color.decode("#64748B");
    public static final Color EXITO = Color.decode("#25834B");
    public static final Color ERROR = Color.decode("#C94B4B");

    //TIPOGRAFÍA
    private static final String FAMILIA_TIPOGRAFICA = "Helvetica Neue";
    public static final Font FUENTE_TITULO = new Font(FAMILIA_TIPOGRAFICA, Font.BOLD, 28);
    public static final Font FUENTE_SUBTITULO = new Font(FAMILIA_TIPOGRAFICA, Font.BOLD, 20);
    public static final Font FUENTE_INDICADOR = new Font(FAMILIA_TIPOGRAFICA, Font.BOLD, 32);
    public static final Font FUENTE_CUERPO = new Font(FAMILIA_TIPOGRAFICA, Font.PLAIN, 14);
    public static final Font FUENTE_BOTON = new Font(FAMILIA_TIPOGRAFICA, Font.BOLD, 14);
    public static final Font FUENTE_AUXILIAR = new Font(FAMILIA_TIPOGRAFICA, Font.PLAIN, 12);

    //ESPACIADOS
    public static final int ESPACIO_XS = 4;
    public static final int ESPACIO_SM = 8;
    public static final int ESPACIO_MD = 16;
    public static final int ESPACIO_LG = 24;
    public static final int ESPACIO_XL = 32;

    //DIMENSIONES
    public static final int ANCHO_VENTANA = 1200;
    public static final int ALTO_VENTANA = 1200;
    public static final int ANCHO_MINIMO_VENTANA = 1000;
    public static final int ALTO_MINIMO_VENTANA = 650;
    public static final int ANCHO_MENU_LATERAL = 220;
    public static final int ALTO_BOTON = 40;
    public static final int ALTO_FILA_TABLA = 36;
    public static final int RADIO_BORDE = 8;

    public static final int TAMANIO_ICONO = 20;
    public static final int ALTO_CAMPO = 50;

    /**
     * Impide la instanciación de esta clase utilitaria.
     */
    private TemaVisual() {
    }
}
