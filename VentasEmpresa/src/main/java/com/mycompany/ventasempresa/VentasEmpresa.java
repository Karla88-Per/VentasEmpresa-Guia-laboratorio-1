package com.mycompany.ventasempresa;

import javax.swing.SwingUtilities;

public class VentasEmpresa {
    public static void main(String[] args) {
        // Ejecuta la interfaz gráfica en el hilo de Swing
        SwingUtilities.invokeLater(() -> {
            Interfaz ventana = new Interfaz();
            ventana.setVisible(true);
        });
    }
}
