package com.inventra.principal;

import com.formdev.flatlaf.FlatLightLaf;
import com.inventra.vista.Login;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

// Clase principal encargada de iniciar INVENTRA.

public class Main {

    public static void main(String[] args) {

        // Aplicamos el diseño moderno de FlatLaf.
    	 FlatLightLaf.setup();

        // Personalizamos los componentes gráficos.
        UIManager.put("Button.arc", 15);
        UIManager.put("Component.arc", 15);
        UIManager.put("TextComponent.arc", 15);
        UIManager.put("Component.focusWidth", 1);

        // Iniciamos la interfaz gráfica de forma segura.
        SwingUtilities.invokeLater(() -> {

            Login ventana = new Login();
            ventana.setVisible(true);

        });
    }
}