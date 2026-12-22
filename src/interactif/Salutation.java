package interactif;

import java.util.Objects;
import java.util.Random;
import java.util.Scanner;

public class Salutation {
    public static void main(String[] args) {
        Scanner clavier = new Scanner(System.in);

        System.out.print("Quel âge as-tu ? ");
        int age = clavier.nextInt();
        clavier.nextLine();
        System.out.print("Comment t'appelles-tu ? ");
        String prenom = clavier.nextLine();

        System.out.println("Bonjour " + prenom + ", dans 10 ans tu auras " + (age + 10) + " ans.");

        clavier.close();







}
}
