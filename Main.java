import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        HashMap<String, Integer> edades = new HashMap<>();

        // clave valor
        edades.put("Ana", 25);
        edades.put("Luis", 30);
        edades.put("Sofía", 22);

        System.out.println(edades); // {Ana=25, Luis=30, Sofía=22}
        System.out.println(edades.get("Ana")); // 25
        System.out.println(edades.containsKey("Luis")); // true
        System.out.println(edades.size()); // 3

        edades.put("Ana", 26); // la clave ya existe: reemplaza el valor
        edades.remove("Luis"); // borra por clave

        System.out.println(edades);

        // Recorrer: se recorren las claves y con cada una se busca su valor
        for (String nombre : edades.keySet()) {
            System.out.println(nombre + " tiene " + edades.get(nombre) + " años");
        }
    }
}