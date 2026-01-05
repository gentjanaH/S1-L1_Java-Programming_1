public class es1 {


    public static String[] elements = new String[5];

    public static int moltiplica(int n1, int n2) {
        return n1 * n2;

    }

    public static String concatena(String s, int n) {

        return s + n;

    }

    public static String[] inserisciInArray(String[] elements, String addStr) {

        return elements;
    }

    public static void main(String[] args) {

        int prodotto = moltiplica(10, 20);
        System.out.println("Il risultato della moltiplicazione è: " + prodotto);

        String concatenaElementi = concatena("ciao", 3);
        System.out.println(concatenaElementi);
    }


}
