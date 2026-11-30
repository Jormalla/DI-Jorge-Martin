package dam.di.gestores;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

import dam.di.VentanaInicioSesion;
import dam.di.config.Config;

/**
 * 
 * GestorSesion
 * Clase dedicada a los métodos que gestionan la sesión del trabajador
 */
public class GestorSesion {
    /**
     * Método para cerrar la sesión actual
     * 
     * @param ventanaActual ventana en la que estamos
     */
    public static void cerrarSesion(JFrame ventanaActual) {
        int respuesta = JOptionPane.showConfirmDialog(ventanaActual, "Se cerrará la sesión\n¿Estás seguro?",
                Config.MSG_TITULO_CONFIRMAR, JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (respuesta == JOptionPane.YES_OPTION) {
            new VentanaInicioSesion().setVisible(true);
            ventanaActual.dispose();
        }
    }

    /**
     * Método para salir del programa
     * @param ventanaActual ventana actual en la que nos ubicamos
     */
    public static void salirDelPrograma(JFrame ventanaActual) {
        int respuesta = JOptionPane.showConfirmDialog(ventanaActual,
                "¿Estás seguro de salir?",
                Config.MSG_TITULO_CONFIRMAR, JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (respuesta == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

}
