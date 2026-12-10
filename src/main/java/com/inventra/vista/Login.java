package com.inventra.vista;

import com.inventra.dao.UsuarioDAO;
import com.inventra.modelo.Usuario;
import com.inventra.servicio.Validador;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.util.Arrays;

// HERENCIA:
// La clase Login hereda de JFrame para crear
// una ventana gráfica de inicio de sesión.

public class Login extends JFrame {

    // ENCAPSULAMIENTO:
    // Los componentes gráficos son privados.

    private JTextField txtUsuario;
    private JPasswordField txtPassword;
    private JButton btnEntrar;
    private JButton btnRegistro;

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    public Login() {

        setTitle("INVENTRA | Inicio de sesión");
        setSize(900, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        crearInterfaz();
    }

    // Construcción de la interfaz gráfica.
    private void crearInterfaz() {

        JPanel principal = new JPanel(new GridLayout(1, 2));

        principal.add(crearPanelIzquierdo());
        principal.add(crearPanelDerecho());

        setContentPane(principal);
    }

    // Panel que presenta la identidad visual del sistema.
    private JPanel crearPanelIzquierdo() {

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Estilo.OSCURO);

        JPanel contenido = new JPanel();
        contenido.setOpaque(false);

        contenido.setLayout(
                new BoxLayout(contenido, BoxLayout.Y_AXIS));

        JLabel icono = new JLabel("▦");
        icono.setFont(new Font("Segoe UI Symbol", Font.BOLD, 65));
        icono.setForeground(new Color(94, 234, 212));

        JLabel titulo = new JLabel("INVENTRA");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 42));
        titulo.setForeground(Color.WHITE);

        JLabel subtitulo = new JLabel(
                "Tu inventario, bajo control.");

        subtitulo.setFont(Estilo.SUBTITULO);
        subtitulo.setForeground(Color.WHITE);

        JLabel descripcion = new JLabel(
                "<html>Gestiona usuarios y productos<br>"
                + "desde un solo lugar.</html>");

        descripcion.setFont(Estilo.NORMAL);
        descripcion.setForeground(new Color(148, 163, 184));

        contenido.add(icono);
        contenido.add(Box.createVerticalStrut(15));
        contenido.add(titulo);
        contenido.add(Box.createVerticalStrut(10));
        contenido.add(subtitulo);
        contenido.add(Box.createVerticalStrut(15));
        contenido.add(descripcion);

        panel.add(contenido);

        return panel;
    }

    // Panel que contiene el formulario de inicio de sesión.
    private JPanel crearPanelDerecho() {

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Estilo.BLANCO);

        JPanel formulario = new JPanel();
        formulario.setOpaque(false);

        formulario.setLayout(
                new BoxLayout(formulario, BoxLayout.Y_AXIS));

        formulario.setPreferredSize(new Dimension(320, 390));

        JLabel titulo = new JLabel("Bienvenido");
        titulo.setFont(Estilo.TITULO);
        titulo.setForeground(Estilo.TEXTO);

        JLabel descripcion = new JLabel(
                "Inicia sesión para continuar.");

        descripcion.setFont(Estilo.NORMAL);
        descripcion.setForeground(Estilo.SECUNDARIO);

        JLabel lblUsuario = new JLabel("Nombre de usuario");
        lblUsuario.setFont(Estilo.NORMAL);

        txtUsuario = new JTextField();
        txtUsuario.setFont(Estilo.NORMAL);

        txtUsuario.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 42));

        txtUsuario.putClientProperty(
                "JTextField.placeholderText",
                "Ingresa tu usuario");

        JLabel lblPassword = new JLabel("Contraseña");
        lblPassword.setFont(Estilo.NORMAL);

        // La contraseña permanece oculta al escribir.
        txtPassword = new JPasswordField();
        txtPassword.setFont(Estilo.NORMAL);
        txtPassword.setEchoChar('•');

        txtPassword.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 42));

        btnEntrar = Estilo.botonPrincipal("Iniciar sesión");

        btnEntrar.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 45));

        btnRegistro = new JButton("Crear una cuenta");
        btnRegistro.setFont(Estilo.BOTON);
        btnRegistro.setForeground(Estilo.PRIMARIO);
        btnRegistro.setContentAreaFilled(false);
        btnRegistro.setBorderPainted(false);
        btnRegistro.setFocusPainted(false);

        btnRegistro.setCursor(
                new Cursor(Cursor.HAND_CURSOR));

        JLabel lblRegistro = new JLabel(
                "¿No tienes una cuenta?");

        lblRegistro.setFont(Estilo.NORMAL);
        lblRegistro.setForeground(Estilo.SECUNDARIO);

        JComponent[] componentes = {
            titulo, descripcion, lblUsuario, txtUsuario,
            lblPassword, txtPassword, btnEntrar,
            lblRegistro, btnRegistro
        };

        for (JComponent componente : componentes) {
            componente.setAlignmentX(Component.LEFT_ALIGNMENT);
        }

        formulario.add(titulo);
        formulario.add(Box.createVerticalStrut(8));
        formulario.add(descripcion);
        formulario.add(Box.createVerticalStrut(30));
        formulario.add(lblUsuario);
        formulario.add(Box.createVerticalStrut(8));
        formulario.add(txtUsuario);
        formulario.add(Box.createVerticalStrut(18));
        formulario.add(lblPassword);
        formulario.add(Box.createVerticalStrut(8));
        formulario.add(txtPassword);
        formulario.add(Box.createVerticalStrut(25));
        formulario.add(btnEntrar);
        formulario.add(Box.createVerticalStrut(20));
        formulario.add(lblRegistro);
        formulario.add(btnRegistro);

        btnEntrar.addActionListener(e -> iniciarSesion());

        btnRegistro.addActionListener(e -> {
            Registro registro = new Registro();
            registro.setVisible(true);
        });

        getRootPane().setDefaultButton(btnEntrar);

        panel.add(formulario);

        return panel;
    }

    // Validar los datos e iniciar sesión.
    private void iniciarSesion() {

        String usuario = txtUsuario.getText().trim();

        char[] caracteres = txtPassword.getPassword();
        String password = new String(caracteres);

        Arrays.fill(caracteres, '\0');

        // Validación obligatoria solicitada por el maestro.
        if (Validador.estaVacio(usuario)
                || Validador.estaVacio(password)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Debe ingresar su usuario y contraseña, "
                    + "si no está registrado debe registrarse.",
                    "Campos obligatorios",
                    JOptionPane.ERROR_MESSAGE);

            return;
        }

        try {

            Usuario usuarioEncontrado =
                    usuarioDAO.autenticar(usuario, password);

            if (usuarioEncontrado != null) {

                JOptionPane.showMessageDialog(
                    this,
                    "Bienvenido, "
                    + usuarioEncontrado.getNombre());

                // Abrir el menu principal
                MenuPrincipal menu = new MenuPrincipal(
                    usuarioEncontrado.getNombre());

                menu.setVisible(true);

                // Cerrar la ventana de inicio de sesion
                dispose();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Usuario o contraseña incorrectos.",
                        "Error de autenticación",
                        JOptionPane.ERROR_MESSAGE);

                txtPassword.setText("");
            }

        } catch (SQLException e) {
        	
        	e.printStackTrace();
        	
            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo conectar con la base de datos.",
                    "Error de conexión",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}