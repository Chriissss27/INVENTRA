package com.inventra.dao;

import java.sql.SQLException;
import java.util.List;

// PATRÓN DE DISEÑO DAO (Data Access Object):
// Separa el acceso a la base de datos de la lógica
// y de las interfaces gráficas del sistema.

// ABSTRACCIÓN:
// La interfaz define las operaciones necesarias
// sin especificar cómo se realizan.

public interface CrudDAO<T> {

    // Crear un nuevo registro.
    boolean crear(T objeto) throws SQLException;

    // Consultar todos los registros.
    List<T> listar() throws SQLException;

    // Buscar un registro por su identificador.
    T buscarPorId(int id) throws SQLException;

    // Actualizar un registro existente.
    boolean actualizar(T objeto) throws SQLException;

    // Eliminar un registro.
    boolean eliminar(int id) throws SQLException;
}