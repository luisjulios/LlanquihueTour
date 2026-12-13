package cl.duoc.llanquihuetour.ui.gui.tema;

import javax.swing.UIManager;

/**
 * Configura los estilos visuales predeterminados de los componentes
 * Swing utilizando las constantes definidas en {@link TemaVisual}.
 */
public final class ConfiguracionVisual {

    /**
     * Impide la instanciación de esta clase utilitaria.
     */
    private ConfiguracionVisual() {
    }

    /**
     * Aplica la configuración visual global de la aplicación.
     * Debe ejecutarse antes de crear los componentes gráficos.
     */
    public static void aplicar() {
        configurarPaneles();
        configurarEtiquetas();
        configurarBotones();
        configurarFormularios();
        configurarTablas();
        configurarPestanas();
        configurarDialogos();
    }

    private static void configurarPaneles() {
        UIManager.put("Panel.background", TemaVisual.FONDO);
        UIManager.put("ScrollPane.background", TemaVisual.FONDO);
        UIManager.put("Viewport.background", TemaVisual.SUPERFICIE);
    }

    private static void configurarEtiquetas() {
        UIManager.put("Label.font", TemaVisual.FUENTE_CUERPO);
        UIManager.put("Label.foreground", TemaVisual.TEXTO);
    }

    private static void configurarBotones() {
        UIManager.put("Button.font", TemaVisual.FUENTE_BOTON);
        UIManager.put("Button.background", TemaVisual.SUPERFICIE);
        UIManager.put("Button.foreground", TemaVisual.TEXTO);
    }

    private static void configurarFormularios() {
        UIManager.put("TextField.font", TemaVisual.FUENTE_CUERPO);
        UIManager.put("TextField.background", TemaVisual.SUPERFICIE);
        UIManager.put("TextField.foreground", TemaVisual.TEXTO);
        UIManager.put("TextField.caretForeground", TemaVisual.TEXTO);
        UIManager.put("TextField.selectionBackground", TemaVisual.PRIMARIO_CLARO);
        UIManager.put("TextField.selectionForeground", TemaVisual.TEXTO);

        UIManager.put("TextArea.font", TemaVisual.FUENTE_CUERPO);
        UIManager.put("TextArea.background", TemaVisual.SUPERFICIE);
        UIManager.put("TextArea.foreground", TemaVisual.TEXTO);
        UIManager.put("TextArea.caretForeground", TemaVisual.TEXTO);
        UIManager.put("TextArea.selectionBackground", TemaVisual.PRIMARIO_CLARO);
        UIManager.put("TextArea.selectionForeground", TemaVisual.TEXTO);

        UIManager.put("ComboBox.font", TemaVisual.FUENTE_CUERPO);
        UIManager.put("ComboBox.background", TemaVisual.SUPERFICIE);
        UIManager.put("ComboBox.foreground", TemaVisual.TEXTO);
        UIManager.put("ComboBox.selectionBackground", TemaVisual.PRIMARIO_CLARO);
        UIManager.put("ComboBox.selectionForeground", TemaVisual.TEXTO);

        UIManager.put("CheckBox.font", TemaVisual.FUENTE_CUERPO);
        UIManager.put("CheckBox.background", TemaVisual.FONDO);
        UIManager.put("CheckBox.foreground", TemaVisual.TEXTO);

        UIManager.put("RadioButton.font", TemaVisual.FUENTE_CUERPO);
        UIManager.put("RadioButton.background", TemaVisual.FONDO);
        UIManager.put("RadioButton.foreground", TemaVisual.TEXTO);

        UIManager.put("Spinner.font", TemaVisual.FUENTE_CUERPO);
        UIManager.put("Spinner.background", TemaVisual.SUPERFICIE);
        UIManager.put("Spinner.foreground", TemaVisual.TEXTO);
    }

    private static void configurarTablas() {
        UIManager.put("Table.font", TemaVisual.FUENTE_CUERPO);
        UIManager.put("Table.background", TemaVisual.SUPERFICIE);
        UIManager.put("Table.foreground", TemaVisual.TEXTO);
        UIManager.put("Table.gridColor", TemaVisual.BORDE);
        UIManager.put("Table.selectionBackground", TemaVisual.PRIMARIO_CLARO);
        UIManager.put("Table.selectionForeground", TemaVisual.TEXTO);
        UIManager.put("Table.rowHeight", TemaVisual.ALTO_FILA_TABLA);

        UIManager.put("TableHeader.font", TemaVisual.FUENTE_BOTON);
        UIManager.put("TableHeader.background", TemaVisual.PRIMARIO_CLARO);
        UIManager.put("TableHeader.foreground", TemaVisual.TEXTO);
    }

    private static void configurarPestanas() {
        UIManager.put("TabbedPane.font", TemaVisual.FUENTE_BOTON);
        UIManager.put("TabbedPane.background", TemaVisual.FONDO);
        UIManager.put("TabbedPane.foreground", TemaVisual.TEXTO);
        UIManager.put("TabbedPane.selected", TemaVisual.SUPERFICIE);
    }

    private static void configurarDialogos() {
        UIManager.put("OptionPane.background", TemaVisual.FONDO);
        UIManager.put("OptionPane.messageFont", TemaVisual.FUENTE_CUERPO);
        UIManager.put("OptionPane.messageForeground", TemaVisual.TEXTO);
        UIManager.put("OptionPane.buttonFont", TemaVisual.FUENTE_BOTON);

        UIManager.put("ToolTip.font", TemaVisual.FUENTE_AUXILIAR);
        UIManager.put("ToolTip.background", TemaVisual.SECUNDARIO);
        UIManager.put("ToolTip.foreground", TemaVisual.SUPERFICIE);
    }
}