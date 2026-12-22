package interactif;

import java.util.Random;

public class LancerDe {
    public static void main(String[] args){
        Random hasard = new Random();

        int de = hasard.nextInt(6) + 1;      // un nombre de 1 à 6

        System.out.println(de);
    }
}
