package com.inventra.modelo;

// ABSTRACCIÓN:
// Representamos las características esenciales de una persona
// mediante una clase abstracta que sirve como base para Usuario.

public abstract class Persona {

    // ENCAPSULAMIENTO:
    // Los atributos son privados y se accede a ellos
    // mediante los métodos getters y setters.

    private String nombre;
    private String apellido;
    private String telefono;
    private String email;

    // Constructor vacío.
    public Persona() {
    }

    // Constructor que recibe los datos personales.
    public Persona(String nombre, String apellido,
                   String telefono, String email) {

        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.email = email;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Método abstracto que será implementado
    // por las clases que hereden de Persona.

    public abstract String obtenerDescripcion();
}