package com.inventra.dao;

import com.inventra.config.ConexionBD;
import com.inventra.modelo.Producto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// PATRÓN DE DISEÑO DAO:
// Centraliza las operaciones de acceso a la tabla
// de productos y las separa de la interfaz gráfica.

// POLIMORFISMO:
// Implementamos los métodos definidos en CrudDAO
// para gestionar objetos de tipo Producto.

public class ProductoDAO implements CrudDAO<Producto> {

    // Registra un nuevo producto en el almacén.
    @Override
    public boolean crear(Producto producto) throws SQLException {


String sql = """
    INSERT INTO productos
    (nombre, marca, categoria, precio, cantidad)
    VALUES (?, ?, ?, ?, ?)
    """;

        try (Connection conexion =
                ConexionBD.getInstancia().conectar();
             PreparedStatement consulta =
                conexion.prepareStatement(sql)) {

            consulta.setString(1, producto.getNombre());
            consulta.setString(2, producto.getMarca());
            consulta.setString(3, producto.getCategoria());
            consulta.setBigDecimal(4, producto.getPrecio());
            consulta.setInt(5, producto.getCantidadDisponible());

            return consulta.executeUpdate() > 0;
        }
    }

    // Consulta todos los productos disponibles.
    @Override
    public List<Producto> listar() throws SQLException {

        List<Producto> productos = new ArrayList<>();


String sql = """
    SELECT * FROM productos
    WHERE deleted_at IS NULL
    ORDER BY nombre
    """;


        try (Connection conexion =
                ConexionBD.getInstancia().conectar();
             PreparedStatement consulta =
                conexion.prepareStatement(sql);
             ResultSet resultado = consulta.executeQuery()) {

            while (resultado.next()) {
                productos.add(convertirProducto(resultado));
            }
        }

        return productos;
    }

    // Busca un producto mediante su identificador.
    @Override
    public Producto buscarPorId(int id) throws SQLException {


String sql = """
    SELECT * FROM productos
    WHERE id = ? AND deleted_at IS NULL
    """;

        try (Connection conexion =
                ConexionBD.getInstancia().conectar();
             PreparedStatement consulta =
                conexion.prepareStatement(sql)) {

            consulta.setInt(1, id);

            try (ResultSet resultado = consulta.executeQuery()) {

                if (resultado.next()) {
                    return convertirProducto(resultado);
                }
            }
        }

        return null;
    }

    // Actualiza los datos de un producto existente.
    @Override
    public boolean actualizar(Producto producto)
            throws SQLException {



String sql = """
    UPDATE productos
    SET nombre = ?,
        marca = ?,
        categoria = ?,
        precio = ?,
        cantidad = ?,
        updated_at = CURRENT_TIMESTAMP
    WHERE id = ? AND deleted_at IS NULL
    """;
   


        try (Connection conexion =
                ConexionBD.getInstancia().conectar();
             PreparedStatement consulta =
                conexion.prepareStatement(sql)) {
    
            consulta.setString(1, producto.getNombre());
            consulta.setString(2, producto.getMarca());
            consulta.setString(3, producto.getCategoria());
            consulta.setBigDecimal(4, producto.getPrecio());
            consulta.setInt(5, producto.getCantidadDisponible());
            consulta.setInt(6, producto.getIdProducto());

            return consulta.executeUpdate() > 0;
        }
    }

    // Eliminación lógica de un producto.
    // El producto deja de aparecer en el listado,
    // pero se conserva su registro en la base de datos.

    @Override
    public boolean eliminar(int id) throws SQLException {


String sql = """
    UPDATE productos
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

    // Convierte los datos obtenidos de MySQL
    // en un objeto de la clase Producto.


private Producto convertirProducto(ResultSet resultado)
        throws SQLException {

    return new Producto(
        resultado.getInt("id"),
        resultado.getString("nombre"),
        resultado.getString("marca"),
        resultado.getString("categoria"),
        resultado.getBigDecimal("precio"),
        resultado.getInt("cantidad")
    );
}

}