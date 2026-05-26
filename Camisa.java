package Resoluciondeproblema.modelo;

public class Camisa extends Ropa{
    private String tipoTela;

    public Camisa(String nombre, String codigo, int stock,
                  double precio, String talla, String tipoTela) {

        super(nombre, codigo, stock, precio, talla);
        this.tipoTela = tipoTela;
    }

    @Override
    public String obtenerDatos() {

        return super.obtenerDatos() +
                "\nTipo de tela: " + tipoTela;
    }
}

