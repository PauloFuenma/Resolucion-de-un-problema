package Resoluciondeproblema.interfaz;

import Resoluciondeproblema.modelo.Camisa;
import Resoluciondeproblema.modelo.Chompa;
import Resoluciondeproblema.modelo.Pantalon;
import Resoluciondeproblema.negocio.Inventario;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        Inventario inventario = new Inventario();
        int opcion;
        do {
            opcion = EntradaDatos.pedirEntero(
                    "===== TIENDA DE ROPA =====\n" +
                            "1. Registrar Camisa\n" +
                            "2. Registrar Pantalón\n" +
                            "3. Registrar Chompa\n" +
                            "4. Mostrar historial de productos\n" +
                            "5. Buscar producto por código\n" +
                            "6. Salir\n\n" +
                            "Seleccione una opción:"
            );
            switch (opcion) {
                case 1:
                    Camisa camisa = new Camisa(
                            EntradaDatos.pedirTexto("Nombre:"),
                            EntradaDatos.pedirTexto("Código:"),
                            EntradaDatos.pedirEntero("Stock:"),
                            EntradaDatos.pedirDouble("Precio:"),
                            EntradaDatos.pedirTexto("Talla:"),
                            EntradaDatos.pedirTexto("Tipo de tela:")
                    );
                    inventario.agregarProducto(camisa);
                    break;
                case 2:
                    Pantalon pantalon = new Pantalon(
                            EntradaDatos.pedirTexto("Nombre:"),
                            EntradaDatos.pedirTexto("Código:"),
                            EntradaDatos.pedirEntero("Stock:"),
                            EntradaDatos.pedirDouble("Precio:"),
                            EntradaDatos.pedirTexto("Talla:"),
                            EntradaDatos.pedirTexto("Estilo:")
                    );
                    inventario.agregarProducto(pantalon);
                    break;
                case 3:
                    Chompa chaqueta = new Chompa(
                            EntradaDatos.pedirTexto("Nombre:"),
                            EntradaDatos.pedirTexto("Código:"),
                            EntradaDatos.pedirEntero("Stock:"),
                            EntradaDatos.pedirDouble("Precio:"),
                            EntradaDatos.pedirTexto("Talla:"),
                            EntradaDatos.pedirBooleano("¿Es impermeable?")
                    );
                    inventario.agregarProducto(chaqueta);
                    break;
                case 4:
                    inventario.mostrarProductos();
                    break;
                case 5:
                    String codigo = EntradaDatos.pedirTexto("Ingrese el código del producto:");
                    inventario.buscarPorCodigo(codigo);
                    break;
                case 6:
                    JOptionPane.showMessageDialog(null, "Saliendo del sistema...");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción inválida");
            }
        } while (opcion != 6);
    }
}