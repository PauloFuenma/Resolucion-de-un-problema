package Resoluciondeproblema.modelo;

public class Chompa extends  Ropa{
    private boolean impermeable;

    public Chompa(String nombre, String codigo, int stock,
                  double precio, String talla, boolean impermeable) {

        super(nombre, codigo, stock, precio, talla);
        this.impermeable = impermeable;
    }

    @Override
    public String obtenerDatos() {

        return super.obtenerDatos() +
                "\nImpermeable: " + (impermeable ? "Sí" : "No");
    }
}
