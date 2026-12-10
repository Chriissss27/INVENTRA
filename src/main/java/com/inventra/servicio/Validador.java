package com.inventra.servicio;

import java.math.BigDecimal;

// Esta clase centraliza las validaciones de los
// formularios de usuarios y productos de INVENTRA.

public final class Validador {

    // Constructor privado porque no necesitamos
    // crear objetos de esta clase.
    private Validador() {
    }

    // Verificar si un campo está vacío.
    public static boolean estaVacio(String texto) {
        return texto == null || texto.isBlank();
    }

    // Validar el formato del correo electrónico.
    public static boolean correoValido(String correo) {

        return !estaVacio(correo)
                && correo.matches(
                    "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }

    // Validar el número de teléfono.
    public static boolean telefonoValido(String telefono) {

        return !estaVacio(telefono)
                && telefono.matches("[0-9+()\\s-]+")
                && telefono.replaceAll("\\D", "")
                           .matches("[0-9]{10,15}");
    }

    // Verificar que la contraseña y su confirmación coincidan.
    public static boolean contrasenasCoinciden(
            String password, String confirmacion) {

        return !estaVacio(password)
                && password.equals(confirmacion);
    }

    // Validar que la contraseña tenga una longitud segura
    // y no supere el límite de BCrypt.
    public static boolean contrasenaValida(String password) {

        return !estaVacio(password)
                && password.length() >= 8
                && password.getBytes(
                    java.nio.charset.StandardCharsets.UTF_8
                ).length <= 72;
    }

    // Validar que el precio sea mayor que cero
    // y compatible con el campo decimal de MySQL.
    public static boolean precioValido(String texto) {

        if (estaVacio(texto)) {
            return false;
        }

        try {
            BigDecimal precio = new BigDecimal(texto);

            return precio.compareTo(BigDecimal.ZERO) > 0
                    && precio.scale() <= 2
                    && precio.compareTo(
                        new BigDecimal("99999999.99")) <= 0;

        } catch (NumberFormatException e) {
            return false;
        }
    }

    // Validar que la cantidad sea un número entero
    // mayor o igual que cero.
    public static boolean cantidadValida(String texto) {

        if (estaVacio(texto)) {
            return false;
        }

        try {
            int cantidad = Integer.parseInt(texto);

            return cantidad >= 0;

        } catch (NumberFormatException e) {
            return false;
        }
    }

    // Verificar la longitud máxima de los campos de texto.
    public static boolean longitudValida(String texto) {

        return !estaVacio(texto) && texto.length() <= 140;
    }
}