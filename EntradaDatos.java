package Resoluciondeproblema.interfaz;

import javax.swing.*;

public class EntradaDatos {
    public static String pedirTexto(String mensaje) {
        String dato;
        do {
            dato = JOptionPane.showInputDialog(mensaje);
            if (dato == null || dato.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Ingrese " + mensaje.toLowerCase());
            }
        } while (dato == null || dato.trim().isEmpty());
        return dato;
    }
    public static int pedirEntero(String mensaje) {
        while (true) {
            try {
                String dato = JOptionPane.showInputDialog(mensaje);
                if (dato == null || dato.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Ingrese " + mensaje.toLowerCase());
                    continue;
                }
                int numero = Integer.parseInt(dato);
                if (numero < 0) {
                    JOptionPane.showMessageDialog(null, "Ingrese un número positivo");
                    continue;
                }
                return numero;
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Ingrese un número entero válido");
            }
        }
    }
    public static double pedirDouble(String mensaje) {
        while (true) {
            try {
                String dato = JOptionPane.showInputDialog(mensaje);
                if (dato == null || dato.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Ingrese " + mensaje.toLowerCase());
                    continue;
                }
                dato = dato.replace(",", ".");
                double numero = Double.parseDouble(dato);
                if (numero < 0) {
                    JOptionPane.showMessageDialog(null, "Ingrese un precio positivo");
                    continue;
                }
                return numero;
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Ingrese un precio válido");
            }
        }
    }
    public static boolean pedirBooleano(String mensaje) {
        while (true) {
            String dato = JOptionPane.showInputDialog(mensaje + "\nEscriba: si o no");
            if (dato == null || dato.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Ingrese si o no");
                continue;
            }
            if (dato.equalsIgnoreCase("si")) {
                return true;
            }
            if (dato.equalsIgnoreCase("no")) {
                return false;
            }
            JOptionPane.showMessageDialog(null, "Ingrese únicamente si o no");
        }
    }
}

