package com.cinesmagenta.app;

import com.cinesmagenta.vista.MainJFrame;
import javax.swing.SwingUtilities;

/**
 * Sistema de Gestión de Cartelera de Cines Magenta con MySQL y Java Swing.
 * @author Jennifer
 */

public class Main {

    public static void main(String[] args) {
        // Probar la conexión con la base de datos
        //System.out.println(DBConnection.estadoConexion());
        
        // Iniciar la interfaz gráfica
        SwingUtilities.invokeLater(() -> {
            MainJFrame ventana = new MainJFrame();
            ventana.setVisible(true);
        });
    }
}
