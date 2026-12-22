package interactif;

import java.util.Scanner;

public class Calculatrice {

    public static void main(String[] args){
        Scanner clavier = new Scanner(System.in);

        System.out.print("Donner le premier nombre : ");
        double premierNombre = clavier.nextDouble();
        System.out.print("Donner le deuxième nombre : ");
        double deuxiemeNombre = clavier.nextDouble();
        clavier.nextLine();
        System.out.print("Donner l'opérateur : ");
        String operateur = clavier.nextLine();

        if (operateur.equals("+")) {
            double resultat = premierNombre + deuxiemeNombre;
            System.out.println("Le resultat est " + resultat);
        } else if (operateur.equals("-")) {
            double resultat = premierNombre - deuxiemeNombre;
            System.out.println("Le resultat est " + resultat);
        } else if (operateur.equals("*")) {
            double resultat = premierNombre * deuxiemeNombre;
            System.out.println("Le resultat est " + resultat);
        }
        else if (operateur.equals("/")) {

            if (deuxiemeNombre==0){
                System.out.println("Mettez un nombre different de 0");
            }
            else{
                double resultat = premierNombre / deuxiemeNombre;
                System.out.println("Le resultat est " + resultat);
            }
        }
        else {
            System.out.println("Operateur inconnu");
        }
        clavier.close();
    }
}
