import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class EjercicioExamen {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Dime una frase: ");
        String frase = sc.nextLine();
        String[] ordenada = frase.trim().split(" ");
        Arrays.sort(ordenada);
        String total = "";
        for (int i = 0; i < ordenada.length; i++) {
            total = ordenada[i].substring(0,ordenada[i].length() -1).toLowerCase() + ordenada[i].substring(ordenada[i].length() -1).toUpperCase();
            System.out.println(total);
        }
    }
}
