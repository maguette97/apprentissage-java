package interactif;

import java.util.Objects;
import java.util.Random;
import java.util.Scanner;

public class DevineLeNombre {
    public static void main(String[] args){
        Random hasard = new Random();
        Scanner clavier = new Scanner(System.in);

        int nombreSecret = hasard.nextInt(100) + 1;
        int nombreEssais=0;
        int proposition=0;
        final int ESSAIS_MAX = 7;

        System.out.println("J'ai choisi un nombre entre 1 et 100. À toi de deviner !");
        do {
            proposition = clavier.nextInt();

            if (proposition<1 || proposition>100) {
                System.out.println("Le nombre doit etre compris entre 1 et 100");
            } else if (proposition > nombreSecret) {
                System.out.println("C'est moins.");
            }
            else if (proposition < nombreSecret){
                System.out.println("C'est plus.");

            }
            nombreEssais++;
        }while (proposition!=nombreSecret && nombreEssais<ESSAIS_MAX);

        if(nombreEssais>=ESSAIS_MAX && proposition!=nombreSecret){
            System.out.print("Perdu ! Le nombre était "+nombreSecret);
        }
        else{
            System.out.println("Bravo ! Tu as trouvé " + proposition + " en " + nombreEssais + " essais");
        }




    }
}
