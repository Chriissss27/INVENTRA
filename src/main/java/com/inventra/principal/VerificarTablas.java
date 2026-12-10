package com.inventra.principal;

import com.inventra.config.ConexionBD;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

// Esta clase permite conocer la estructura de las tablas
// de la base de datos sin modificar sus registros.

public class VerificarTablas {

    public static void main(String[] args) {

        try (Connection conexion =
                ConexionBD.getInstancia().conectar();
             Statement consulta = conexion.createStatement()) {

            String[] tablas = {"usuarios", "productos"};

            for (String tabla : tablas) {

                System.out.println("\nTABLA: " + tabla);
                System.out.println("--------------------------");

                try (ResultSet resultado =
                        consulta.executeQuery("DESCRIBE " + tabla)) {

                    while (resultado.next()) {

                        System.out.println(
                            resultado.getString("Field") + " | " +
                            resultado.getString("Type") + " | " +
                            resultado.getString("Key"));
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}