import java.util.Arrays;

public class Arreglos {
    public static void main(String[] args) {
        // Forma 1: con valores desde el inicio
        Integer[] notas = { 90, 85, 70 };

        String[] frutas = {"manzana", "pera", "mango"};

        String ejemplo = "[90, 85, 70]";

        // Forma 2: indicando el tamaño y llenando después
        String[] nombres = new String[3];
        nombres[0] = "Ana";
        nombres[1] = "Luis";
        nombres[2] = "Sofía";

        System.out.println(Arrays.toString(notas));
        // System.out.println(notas.length); // 3 (tamaño)

        notas[2] = 100; // cambiar un valor
        // System.out.println(notas[2]);

        // Recorrer el arreglo
        for (int i = 0; i < nombres.length; i++) {
            if (i == 2) {
                System.out.print(nombres[i] + " ");
            } else {
                System.out.print(nombres[i] + ", ");
            }
        }
    }
}
