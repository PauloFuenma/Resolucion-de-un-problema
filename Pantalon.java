package Resoluciondeproblema.modelo;

public class Pantalon extends Ropa{
    private String estilo;

    public Pantalon(String nombre, String codigo, int stock,
                    double precio, String talla, String estilo) {

        super(nombre, codigo, stock, precio, talla);
        this.estilo = estilo;
    }

    @Override
    public String obtenerDatos() {

        return super.obtenerDatos() +
                "\nEstilo: " + estilo;
    }
}