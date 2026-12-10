package com.inventra.principal;

import com.inventra.modelo.Usuario;
import com.inventra.dao.UsuarioDAO;
import javax.swing.*;

public class CrearCuenta {

    public static void main(String[] args) {

        try {
            JPasswordField campo = new JPasswordField();

            int opcion = JOptionPane.showConfirmDialog(
                null, campo, "Escribe tu contraseña",
                JOptionPane.OK_CANCEL_OPTION);

            if (opcion != JOptionPane.OK_OPTION) {
                return;
            }

            String password = new String(campo.getPassword());

            if (password.isBlank()) {
                return;
            }

            Usuario usuario = new Usuario(
                0,
                "chris.marte",
                "Chris Lauri",
                "Marte Beltran",
                "",
                "20251113@itla.edu.do",
                password
            );

            UsuarioDAO dao = new UsuarioDAO();

            if (dao.crear(usuario)) {
                System.out.println("Cuenta creada correctamente.");
            } else {
                System.out.println("No se pudo crear la cuenta.");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}