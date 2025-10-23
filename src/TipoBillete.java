public class TipoBillete {

    private String nombre;
    private double precio;
    private int tipoPapel;
    private int tipoImpresion; 

    public TipoBillete(String nombre, double precio, int tipoPapel, int tipoImpresion) {
        this.nombre = nombre;
        this.precio = precio;
        this.tipoPapel = tipoPapel;
        this.tipoImpresion = tipoImpresion;
    }
    
    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getTipoPapel() {
        return tipoPapel;
    }

    public int getTipoImpresion() {
        return tipoImpresion;
    }

    @Override
    public String toString() {
        return "Billete: " + nombre + " - Precio: $" + precio;
    }
}