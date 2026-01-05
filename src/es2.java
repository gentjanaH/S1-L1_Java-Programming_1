import java.util.Arrays;
import java.util.Scanner;

public class es2 {


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Il tuo nome");
        String name = sc.nextLine();
        System.out.println("Nome:" + " " + name);

        System.out.println("Il tuo cognome");
        String surname = sc.nextLine();
        System.out.println("Cognome:" + " " + surname);

        System.out.println("La tua mail");
        String email = sc.nextLine();
        System.out.println("E-mail:" + " " + email);

        String[] valori = {name, surname, email};
        System.out.println(Arrays.toString(valori));
       

    }


}



