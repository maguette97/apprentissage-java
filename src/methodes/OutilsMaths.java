package methodes;

public class OutilsMaths {
    public static void main (String[] args){

        int n =20;
        boolean estPair = estPair(n);

        System.out.println(estPair);

        int a = 5;
        int b = 2;
        int c = 7;
        int max = max(a,b);
        int max3 = max (a, max(b,c));

        System.out.println("Le plus grand est :"+max);
        System.out.println("Le plus grand est :"+max3);
        System.out.println(n + "! = " + factorielle(n));

        int nombre=12321;
        int original = nombre;
        boolean estPalindrome=estPalindrome(nombre);
        System.out.println(inverser(nombre));
        System.out.println(estPalindrome);

        afficherTriangle(3);

        System.out.println();

        afficherTriangle(5);


    }
    static boolean estPair (int n){
        return n%2==0;
    }

    static int max(int a, int b){
        if (a>b){
            return a;
        }
        else {
            return b;
        }
    }

    static int max3(int a, int b, int c) {
        return max(a, max(b, c));
    }

    static long factorielle(int n){
        long resultat = 1;
        for (int i=1; i<=n; i++){
            resultat=resultat*i;

        }
        return resultat;

    }

    static int inverser(int nombre){
        int resultat = 0;
        while(nombre>0){
            int chiffre = nombre%10;
            resultat = (resultat*10) + chiffre;
            nombre = nombre / 10;
        }
        return resultat;

    }

    static boolean estPalindrome(int nombre) {
        return inverser(nombre) == nombre;
    }
    static void afficherTriangle(int hauteur){
        String etoile = "*";
        for (int ligne = 1; ligne <= hauteur; ligne++) {

            for (int colonne = 1; colonne <= ligne; colonne++) {
                System.out.print(etoile);
            }

            System.out.println();
        }

    }



}
