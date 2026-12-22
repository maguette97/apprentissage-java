package interactif;

import java.util.Scanner;

public class SaisieControlee {
    public  static void main(String[] args){
        Scanner clavier = new Scanner(System.in);

        int saisie;

        do {
            System.out.print("Donne une note entre 0 et 20 : ");
            saisie = clavier.nextInt();
        } while (saisie < 1 || saisie > 20);

        System.out.println("Merci, tu as donné " + saisie);
    }
}
