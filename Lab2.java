
import java.util.*;

public class Lab2 {

    public static void main(String[] args) {

        Scanner jere = new Scanner(System.in);

        System.out.println("Ingrese la nota del estudiante:");
        int nota = jere.nextInt();

        if (nota >= 70) {
            System.out.println("APROBADO");

            if (nota >= 90 && nota <= 100) {
                System.out.println("Excelente");
            } else if (nota >= 80 && nota <= 89) {
                System.out.println("Bueno");
            } else if (nota >= 70 && nota <= 79) {
                System.out.println("Regular");
            }

        } else {
            System.out.println("REPROBADO");
        }

    }
}
