import java.util.ArrayList;
import java.util.List;
import java.util.Scanner; 

import java.util.Scanner;

public class MaquinaExpendedora {

    private Impresora impresora;
    private Monedero monedero;
    private List<TipoBillete> tiposDeBillete;
    private Scanner scanner;


    public MaquinaExpendedora(Impresora impresora, Monedero monedero) {
        this.impresora = impresora;
        this.monedero = monedero;
        this.tiposDeBillete = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }

}
