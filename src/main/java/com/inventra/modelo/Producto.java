package com.inventra.modelo;

import java.math.BigDecimal;

// Esta clase representa los productos registrados
// en el almacén de INVENTRA.

public class Producto {

    // ENCAPSULAMIENTO:
    // Los atributos son privados y se manejan
    // mediante getters y setters.

    private int idProducto;
    private String nombre;
    private String marca;
    private String categoria;
    private BigDecimal precio;
    private int cantidadDisponible;

    // Constructor vacío.
    public Producto() {
    }

    // Constructor con todos los datos del producto.
    public Producto(int idProducto, String nombre,
                    String marca, String categoria,
                    BigDecimal precio, int cantidadDisponible) {

        this.idProducto = idProducto;
        this.nombre = nombre;
        this.marca = marca;
        this.categoria = categoria;
        this.precio = precio;
        this.cantidadDisponible = cantidadDisponible;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public int getCantidadDisponible() {
        return cantidadDisponible;
    }

    public void setCantidadDisponible(int cantidadDisponible) {
        this.cantidadDisponible = cantidadDisponible;
    }

    // POLIMORFISMO:
    // Sobrescribimos el método toString para
    // representar el producto mediante su nombre y marca.

    @Override
    public String toString() {
        return nombre + " - " + marca;
    }
}