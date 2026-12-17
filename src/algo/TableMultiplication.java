package algo;

public class TableMultiplication {
    public static void main(String[] args) {
        int nombre = 7;
        for (int i = 1; i <= 10; i++) {
            int res = nombre * i;
            System.out.println(nombre + " x " + i + " = " + res);
        }
    }
}
