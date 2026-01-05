import java.util.Arrays;

public class es1 {


    public static String[] elements = new String[5];

    public static int moltiplica(int n1, int n2) {
        return n1 * n2;

    }

    public static String concatena(String s, int n) {

        return s + n;

    }

    public static String[] inserisciInArray(String[] elements, String addStr) {

        String[] risultato = new String[6];
        risultato[0] = elements[0];
        risultato[1] = elements[1];
        risultato[2] = addStr;
        risultato[3] = elements[2];
        risultato[4] = elements[3];
        risultato[5] = elements[4];

        return risultato;
    }

    public static void main(String[] args) {

        int prodotto = moltiplica(10, 20);
        System.out.println("Il risultato della moltiplicazione è: " + prodotto);

        String concatenaElementi = concatena("ciao", 3);
        System.out.println(concatenaElementi);

        String[] iniziali = {"uno", "due", "tre", "quattro", "cinque"};
        String[] arrayFinale = inserisciInArray(iniziali, "Nuovo");

        System.out.println(Arrays.toString(arrayFinale));

    }


}
