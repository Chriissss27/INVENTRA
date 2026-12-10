package com.inventra.modelo;

// HERENCIA:
// Usuario hereda los atributos y métodos de la clase Persona.

public class Usuario extends Persona {

    // ENCAPSULAMIENTO:
    // Los atributos son privados para proteger los datos.

    private int idUser;
    private String userName;
    private String password;

    // Constructor vacío.
    public Usuario() {
    }

    // Constructor que recibe los datos del usuario.
    public Usuario(int idUser, String userName,
                   String nombre, String apellido,
                   String telefono, String email,
                   String password) {

        // Llamamos al constructor de la clase padre.
        super(nombre, apellido, telefono, email);

        this.idUser = idUser;
        this.userName = userName;
        this.password = password;
    }

    public int getIdUser() {
        return idUser;
    }

    public void setIdUser(int idUser) {
        this.idUser = idUser;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // POLIMORFISMO:
    // Sobrescribimos el método abstracto de Persona
    // para proporcionar una descripción del usuario.

    @Override
    public String obtenerDescripcion() {
        return getNombre() + " " + getApellido()
                + " - Usuario: " + userName;
    }
}