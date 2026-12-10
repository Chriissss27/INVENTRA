package com.inventra.dao;

import com.inventra.config.ConexionBD;
import com.inventra.modelo.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.mindrot.jbcrypt.BCrypt;

// PATRÓN DE DISEÑO DAO:
// Esta clase centraliza las operaciones de acceso
// a la tabla de usuarios de la base de datos.

// POLIMORFISMO:
// Implementamos los métodos definidos en la interfaz CrudDAO.

public class UsuarioDAO implements CrudDAO<Usuario> {

    // Registrar un nuevo usuario.
    @Override
    public boolean crear(Usuario usuario) throws SQLException {

    	String sql = """
    		    INSERT INTO usuarios
    		    (usuario, nombre, apellido, telefono, correo, password)
    		    VALUES (?, ?, ?, ?, ?, ?)
    		    """;
    	
        // Protegemos la contraseña mediante BCrypt.
        String passwordHash = BCrypt.hashpw(
                usuario.getPassword(), BCrypt.gensalt());

        try (Connection conexion =
                ConexionBD.getInstancia().conectar();
             PreparedStatement consulta =
                conexion.prepareStatement(sql)) {

            consulta.setString(1, usuario.getUserName());
            consulta.setString(2, usuario.getNombre());
            consulta.setString(3, usuario.getApellido());
            consulta.setString(4, usuario.getTelefono());
            consulta.setString(5, usuario.getEmail());
            consulta.setString(6, passwordHash);

            return consulta.executeUpdate() > 0;
        }
    }

    // Consultar todos los usuarios activos.
    @Override
    public List<Usuario> listar() throws SQLException {

        List<Usuario> usuarios = new ArrayList<>();


String sql = """
    SELECT id, usuario, nombre, apellido,
           telefono, correo
    FROM usuarios
    WHERE deleted_at IS NULL
    ORDER BY nombre
    """;


        try (Connection conexion =
                ConexionBD.getInstancia().conectar();
             PreparedStatement consulta =
                conexion.prepareStatement(sql);
             ResultSet resultado = consulta.executeQuery()) {

            while (resultado.next()) {
                usuarios.add(convertirUsuario(resultado));
            }
        }

        return usuarios;
    }

    // Buscar un usuario mediante su identificador.
    @Override
    public Usuario buscarPorId(int id) throws SQLException {


String sql = """
    SELECT id, usuario, nombre, apellido,
           telefono, correo
    FROM usuarios
    WHERE id = ? AND deleted_at IS NULL
    """;


        try (Connection conexion =
                ConexionBD.getInstancia().conectar();
             PreparedStatement consulta =
                conexion.prepareStatement(sql)) {

            consulta.setInt(1, id);

            try (ResultSet resultado = consulta.executeQuery()) {

                if (resultado.next()) {
                    return convertirUsuario(resultado);
                }
            }
        }

        return null;
    }

    // Actualizar los datos de un usuario registrado.
    @Override
    public boolean actualizar(Usuario usuario)
            throws SQLException {

    	String sql = """
    		    UPDATE usuarios
    		    SET usuario = ?, nombre = ?, apellido = ?,
    		        telefono = ?, correo = ?,
    		        updated_at = CURRENT_TIMESTAMP
    		    WHERE id = ? AND deleted_at IS NULL
    		    """;
    	
        try (Connection conexion =
                ConexionBD.getInstancia().conectar();
             PreparedStatement consulta =
                conexion.prepareStatement(sql)) {

            consulta.setString(1, usuario.getUserName());
            consulta.setString(2, usuario.getNombre());
            consulta.setString(3, usuario.getApellido());
            consulta.setString(4, usuario.getTelefono());
            consulta.setString(5, usuario.getEmail());
            consulta.setInt(6, usuario.getIdUser());

            return consulta.executeUpdate() > 0;
        }
    }

    // Eliminación lógica del usuario.
    // Conservamos el registro en la base de datos,
    // pero deja de aparecer en el sistema.

    @Override
    public boolean eliminar(int id) throws SQLException {

    	String sql = """
    		    UPDATE usuarios
    		    SET deleted_at = CURRENT_TIMESTAMP
    		    WHERE id = ? AND deleted_at IS NULL
    		    """;
    	
        try (Connection conexion =
                ConexionBD.getInstancia().conectar();
             PreparedStatement consulta =
                conexion.prepareStatement(sql)) {

            consulta.setInt(1, id);

            return consulta.executeUpdate() > 0;
        }
    }

    // Verifica las credenciales para iniciar sesión.
    public Usuario autenticar(String userName, String password)
            throws SQLException {


String sql = """
    SELECT * FROM usuarios
    WHERE usuario = ? AND deleted_at IS NULL
    """;


        try (Connection conexion =
                ConexionBD.getInstancia().conectar();
             PreparedStatement consulta =
                conexion.prepareStatement(sql)) {

            consulta.setString(1, userName);

            try (ResultSet resultado = consulta.executeQuery()) {

                if (resultado.next()) {

                    String passwordHash =
                            resultado.getString("Password");

                    try {
                        if (BCrypt.checkpw(password, passwordHash)) {
                            return convertirUsuario(resultado);
                        }
                    } catch (IllegalArgumentException e) {
                        return null;
                    }
                }
            }
        }

        return null;
    }

    // Convierte un registro de MySQL en un objeto Usuario.
    // No incluimos la contraseña para proteger los datos.

    private Usuario convertirUsuario(ResultSet resultado)
            throws SQLException {


return new Usuario(
    resultado.getInt("id"),
    resultado.getString("usuario"),
    resultado.getString("nombre"),
    resultado.getString("apellido"),
    resultado.getString("telefono"),
    resultado.getString("correo"),
    null
);

    }
}