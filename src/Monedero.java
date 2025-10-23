public class Monedero {

    private int dineroIntroducido = 0;

    public int cantidadIntroducida() {
        System.out.println("[Monedero] Cliente introdujo: $" + dineroIntroducido);
        return this.dineroIntroducido;
    }
    
    public void introducirDinero(int cantidad) {
        if (cantidad > 0) {
            this.dineroIntroducido += cantidad;
            System.out.println("[Monedero] Dinero introducido: $" + cantidad);
        } else {
            System.out.println("[Monedero] Error: La cantidad debe ser positiva");
        }
    }

    public boolean esPosibleSuministrar(int cantidad) {
        System.out.println("[Monedero] Verificando si puede dar $" + cantidad + " de cambio...");
        return true; 
    }

    public void suministrar(int cantidad) {
        System.out.println("[Monedero] Suministrando $" + cantidad + " de cambio.");
        this.dineroIntroducido = 0;
    }

    public void devolverCantidadIntroducida() {
        System.out.println("[Monedero] Devolviendo $" + dineroIntroducido + " al cliente.");
        this.dineroIntroducido = 0; 
    }
}
