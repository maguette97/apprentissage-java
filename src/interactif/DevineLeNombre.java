package interactif;

import java.util.Random;
import java.util.Scanner;

public class DevineLeNombre {
    public static void main(String[] args){
        Random hasard = new Random();
        Scanner clavier = new Scanner(System.in);

        int de = hasard.nextInt(100) + 1;
        int compteur=0;
        int saisie=0;

        do {

            System.out.println(de);
            System.out.println("J'ai choisi un nombre entre 1 et 100. À toi de deviner !");
            saisie = clavier.nextInt();

            if (saisie < de) {
                System.out.println("C'est plus.");
            } else if (saisie > de) {
                System.out.println("C'est moins.");
            }
            compteur++;
        }while (saisie!=de);
        System.out.print("Bravo ! Tu as trouvé " + saisie + " en " + compteur + " essais");
        clavier.close();


    }
}
