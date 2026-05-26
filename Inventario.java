package Resoluciondeproblema.negocio;

import Resoluciondeproblema.modelo.Ropa;

import javax.swing.*;
import java.util.ArrayList;

public class Inventario {
    private ArrayList<Ropa> listaRopa;
    public Inventario() {
        listaRopa = new ArrayList<>();
    }
    public void agregarProducto(Ropa ropa) {
        listaRopa.add(ropa);
        JOptionPane.showMessageDialog(null, "Producto agregado correctamente");
    }
    public void mostrarProductos() {
        if (listaRopa.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay productos registrados");
            return;
        }
        String texto = "===== HISTORIAL DE PRODUCTOS =====\n\n";
        for (Ropa ropa : listaRopa) {
            texto += ropa.obtenerDatos() + "\n----------------------\n";
        }
        JOptionPane.showMessageDialog(null, texto);
    }
    public void buscarPorCodigo(String codigo) {
        for (Ropa ropa : listaRopa) {
            if (ropa.getCodigo().equalsIgnoreCase(codigo)) {
                JOptionPane.showMessageDialog(null,
                        "Producto encontrado:\n\n" + ropa.obtenerDatos());
                return;
            }
        }
        JOptionPane.showMessageDialog(null, "No existe un producto con ese código");
    }
}