public class Impresora {

    public boolean tieneTinta() {
        System.out.println("[Impresora] Verificando tinta...");
        return true; 
    }

    public boolean tieneBilletes(int tipoPapel) {
        System.out.println("[Impresora] Verificando papel tipo " + tipoPapel + "...");
        return true; 
    }

    public void imprimirYExpulsarBillete(int tipoImpresion) {
        System.out.println("[Impresora] Imprimiendo billete con código " + tipoImpresion + ".");
        System.out.println("[Impresora] Billete expulsado.");
    }
}
