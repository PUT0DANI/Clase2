import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class karmico {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Dime el dia de tu cumpleaños: ");
        int dia = sc.nextInt();
        System.out.print("Dime el mes de tu cumpleaños: ");
        int mes = sc.nextInt();
        System.out.print("Dime el dia de tu cumpleaños: ");
        int anio = sc.nextInt();
        boolean bien = false;
        ArrayList<Integer> numeros = new ArrayList<>();
        // Añadir cifras dias
        if (dia < 10){
            numeros.add(dia);
        } else if ( dia < 32) {

            numeros.add(dia/10);
            numeros.add(dia%10);
        }else {
            System.out.println("Es imposible que hayas nacido en ese dia.");
            bien = true;
        }
        //Añadir cifras meses
        if (mes < 10){
            numeros.add(mes);
        } else if (mes < 13) {
            numeros.add(mes/10);
            numeros.add(mes%10);
        }else {
            System.out.println("Es imposible que hayas nacido en ese mes.");
            bien = true;


        }
        // Añadir cifras años
        int parte1 = 0;
        int parte2 = 0;
        if (anio > 1910 && anio < LocalDate.now().getYear()){
            parte1 = anio/100;
            parte2 = anio%100;
            numeros.add(parte1/10);
            numeros.add(parte1%10);
            numeros.add(parte2/10);
            numeros.add(parte2%10);
        } else {
            System.out.println("Es imposible que hayas nacido en ese año.");
            bien = true;

        }

        // MOSTRAR EL ARRAY CON LOS NUMEROS
        //if (!bien){
        //    for (int i : numeros){
        //       System.out.println(i + ", ");
        //    }
        //}

        // Sumar y sascar numero Karmico
        int suma = 0;
        for (int i : numeros){
            suma += i;
        }
        int karmico = 0;
        if (suma >= 10){
            karmico = suma/10 + suma%10;
        }
        System.out.println("Tu numero karmico es: " + karmico);

    }
}
