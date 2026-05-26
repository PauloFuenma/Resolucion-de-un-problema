package Resoluciondeproblema.modelo;

import javax.swing.*;

public class Ropa {
    private String nombre;
    private String codigo;
    private int stock;
    private double precio;
    private String talla;

    public Ropa(String nombre, String codigo, int stock, double precio, String talla) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.stock = stock;
        this.precio = precio;
        this.talla = talla;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public int getStock() {
        return stock;
    }

    public double getPrecio() {
        return precio;
    }

    public String getTalla() {
        return talla;
    }

    public void mostrarDatos() {

        JOptionPane.showMessageDialog(null,
                "Nombre: " + getNombre() +
                        "\nCódigo: " + getCodigo() +
                        "\nStock: " + getStock() +
                        "\nPrecio: $" + getPrecio() +
                        "\nTalla: " + getTalla()
        );
    }

    public String obtenerDatos() {

        return "Nombre: " + getNombre() +
                "\nCódigo: " + getCodigo() +
                "\nStock: " + getStock() +
                "\nPrecio: $" + getPrecio() +
                "\nTalla: " + getTalla();
    }
}