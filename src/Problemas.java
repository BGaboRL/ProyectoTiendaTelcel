import java.util.Arrays;
import java.util.Scanner;

public class Problemas {
    public static void main(String[] args) {
        //Problema 1: Imprimir números impares en orden descendente entre 1-100
        for (int i = 100; i > 0 ; i--) {
            if (!(i % 2 == 0)) System.out.print(i + " ");
        }
        System.out.println();

        //Problema2: Serie de números ordenados de menor a mayor
        int[] nuumeros = {250, 100,23,145,122,432,107,109,265,194,1};
        int[] ordenadors = Arrays.stream(nuumeros).sorted().toArray();
        for (int ordenador : ordenadors) {
            System.out.print(ordenador + " ");
        }

        System.out.println();

        //Problema 3: Programa que lee 3 números y retorna el valor más grande
        Scanner sc = new Scanner(System.in);
        System.out.println("1er numero");
        int uno = sc.nextInt();
        System.out.println("2do numero");
        int dos = sc.nextInt();
        System.out.println("3er numero");
        int tres = sc.nextInt();

        if (uno > dos && uno > tres){
            System.out.println("Mayor: " + uno);
        } else if (dos > uno && dos > tres) {
            System.out.println("Mayor: " + dos);
        } else{
            System.out.println("Mayor: " + tres);
        }
    }
}
