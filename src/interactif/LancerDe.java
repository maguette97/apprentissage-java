package interactif;

import java.util.Random;

public class LancerDe {
    public static void main(String[] args){
        Random hasard = new Random();

        int compteur = 0;

        for (int i=0; i<10; i++){
            int de = hasard.nextInt(6) + 1;      // un nombre de 1 à 6
            System.out.println(de);

            if(de==6){
                System.out.println(i);
                compteur++;
            }
        }

        System.out.println("6 est sorti "+compteur+ " fois");
    }
}
