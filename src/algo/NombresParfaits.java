package algo;

public class NombresParfaits {
    public static void main(String[] args) {

        for (int n = 1; n<=10000; n++){
            int somme = 0;
            for (int i = 1; i < n; i++){
                if (n%i==0 ){
                    somme = somme + i;
                }
            }
            if(n == somme){
                System.out.println(somme);
            }
        }
    }

}
