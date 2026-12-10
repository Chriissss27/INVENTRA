package com.inventra.vista;

import com.inventra.dao.UsuarioDAO;
import com.inventra.modelo.Usuario;
import javax.swing.*;
import java.awt.*;

public class Registro extends JFrame {

    private static final long serialVersionUID = 1L;

    private JTextField txtNombre = new JTextField();
    private JTextField txtApellido = new JTextField();
    private JTextField txtUsuario = new JTextField();
    private JTextField txtTelefono = new JTextField();
    private JTextField txtEmail = new JTextField();

    private JPasswordField txtPassword = new JPasswordField();
    private JPasswordField txtConfirmar = new JPasswordField();

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    public Registro() {

        setTitle("INVENTRA | Crear cuenta");
        setSize(480, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

        Color azulOscuro = new Color(20, 35, 75);
        Color azulClaro = new Color(0, 130, 180);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(0, 1, 5, 5));
        panel.setBackground(Color.WHITE);
        panel.setBorder(
            BorderFactory.createEmptyBorder(20, 35, 20, 35)
        );

        JLabel titulo = new JLabel("Crear una cuenta");
        titulo.setFont(new Font("Arial", Font.BOLD, 25));
        titulo.setForeground(azulOscuro);

        panel.add(titulo);

        panel.add(new JLabel("Nombre"));
        panel.add(txtNombre);

        panel.add(new JLabel("Apellido"));
        panel.add(txtApellido);

        panel.add(new JLabel("Nombre de usuario"));
        panel.add(txtUsuario);

        panel.add(new JLabel("Teléfono"));
        panel.add(txtTelefono);

        panel.add(new JLabel("Correo electrónico"));
        panel.add(txtEmail);

        panel.add(new JLabel("Contraseña"));
        panel.add(txtPassword);

        panel.add(new JLabel("Confirmar contraseña"));
        panel.add(txtConfirmar);

        JButton btnRegistrar = new JButton("Crear cuenta");
        btnRegistrar.setBackground(azulClaro);
        btnRegistrar.setForeground(Color.WHITE);
        btnRegistrar.setFocusPainted(false);

        JButton btnVolver = new JButton("Volver al inicio");

        panel.add(btnRegistrar);
        panel.add(btnVolver);

        btnRegistrar.addActionListener(e -> registrar());

        btnVolver.addActionListener(e -> dispose());

        add(panel);
    }

    // Validar los datos antes de guardar el usuario.
    private void registrar() {

        String nombre = txtNombre.getText().trim();
        String apellido = txtApellido.getText().trim();
        String usuario = txtUsuario.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String email = txtEmail.getText().trim();

        String password = new String(txtPassword.getPassword());
        String confirmar = new String(txtConfirmar.getPassword());

        if (nombre.isEmpty() || apellido.isEmpty()
                || usuario.isEmpty() || email.isEmpty()
                || password.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                "Completa los campos obligatorios.");
            return;
        }

        if (!email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {

            JOptionPane.showMessageDialog(this,
                "Introduce un correo válido.");
            return;
        }

        if (password.length() < 8 ||
                password.getBytes(java.nio.charset.StandardCharsets.UTF_8).length > 72) {

            JOptionPane.showMessageDialog(this,
                "La contraseña debe tener al menos 8 caracteres y un máximo de 72 bytes.");
            return;
        }

        if (!password.equals(confirmar)) {

            JOptionPane.showMessageDialog(this,
                "Las contraseñas no coinciden.");
            return;
        }

        // Crear el objeto Usuario y guardarlo en MySQL.
        try {

            Usuario nuevo = new Usuario(
                0, usuario, nombre, apellido,
                telefono, email, password
            );

            if (usuarioDAO.crear(nuevo)) {

                JOptionPane.showMessageDialog(this,
                    "¡Cuenta creada correctamente!");

                dispose();

            } else {

                JOptionPane.showMessageDialog(this,
                    "No se pudo crear la cuenta. Verifica los datos.");
            }

        } catch (Exception e) {
        	
        	e.printStackTrace();

            JOptionPane.showMessageDialog(this,
                "Error al registrar el usuario.");
        }
    }
}