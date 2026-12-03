import java.util.ArrayList;

public class Arraylist {
    public static void main(String[] args) {
        ArrayList<String> frutas = new ArrayList<>();

        frutas.add("Manzana");
        frutas.add("Pera");
        frutas.add("Uva");

        frutas.set(2, "Banano");

        System.out.println(frutas.size());

        for (String fruta : frutas) {
            System.out.println(fruta);
        }

    }
}