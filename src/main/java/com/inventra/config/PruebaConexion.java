package com.inventra.config;

import java.sql.Connection;
import java.sql.SQLException;

// Esta clase permite comprobar que la conexión
// con la base de datos remota funciona correctamente.

public class PruebaConexion {

    public static void main(String[] args) {

        System.out.println("Iniciando INVENTRA...");
        System.out.println("Conectando a MySQL...");

        try (Connection conexion =
                ConexionBD.getInstancia().conectar()) {

            System.out.println("Conexión exitosa.");
            System.out.println("Base de datos: "
                    + conexion.getCatalog());

        } catch (SQLException e) {

            System.out.println("Error de conexión:");
            System.out.println(e.getMessage());
        }
    }
}