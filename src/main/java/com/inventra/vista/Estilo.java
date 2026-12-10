package com.inventra.vista;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.BorderFactory;

// Esta clase centraliza los elementos visuales
// para mantener un diseño uniforme en INVENTRA.

public final class Estilo {

    // Paleta de colores del sistema.
    public static final Color PRIMARIO =
            new Color(15, 118, 110);

    public static final Color OSCURO =
            new Color(15, 23, 42);

    public static final Color FONDO =
            new Color(241, 245, 249);

    public static final Color BLANCO =
            Color.WHITE;

    public static final Color TEXTO =
            new Color(30, 41, 59);

    public static final Color SECUNDARIO =
            new Color(100, 116, 139);

    public static final Color PELIGRO =
            new Color(220, 38, 38);

    public static final Color BORDE =
            new Color(203, 213, 225);

    // Fuentes utilizadas en las ventanas.
    public static final Font TITULO =
            new Font("Segoe UI", Font.BOLD, 30);

    public static final Font SUBTITULO =
            new Font("Segoe UI", Font.BOLD, 18);

    public static final Font NORMAL =
            new Font("Segoe UI", Font.PLAIN, 14);

    public static final Font BOTON =
            new Font("Segoe UI", Font.BOLD, 14);

    // Constructor privado para evitar instancias innecesarias.
    private Estilo() {
    }

    // Crea botones con el estilo principal del sistema.
    public static JButton botonPrincipal(String texto) {

        JButton boton = new JButton(texto);

        boton.setBackground(PRIMARIO);
        boton.setForeground(BLANCO);
        boton.setFont(BOTON);
        boton.setFocusPainted(false);

        boton.setBorder(
            BorderFactory.createEmptyBorder(12, 20, 12, 20));

        boton.setCursor(new java.awt.Cursor(
            java.awt.Cursor.HAND_CURSOR));

        boton.putClientProperty("JButton.buttonType", "roundRect");

        return boton;
    }

    // Crea botones para acciones de eliminación.
    public static JButton botonEliminar(String texto) {

        JButton boton = botonPrincipal(texto);
        boton.setBackground(PELIGRO);

        return boton;
    }

    // Crea botones para acciones secundarias.
    public static JButton botonSecundario(String texto) {

        JButton boton = botonPrincipal(texto);
        boton.setBackground(OSCURO);

        return boton;
    }
}