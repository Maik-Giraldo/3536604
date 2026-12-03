public class PruebaDiaSemana {
    public static void main(String[] args) {
        DiaSemana hoy = DiaSemana.LUNES;
        System.out.println(hoy);

        switch (hoy) {
            case SABADO:
            case DOMINGO:
                System.out.println("Fin de semana");
                break;
            default:
                System.out.println("Día de estudio");

                // Recorrer todos los valores
                for (DiaSemana dia : DiaSemana.values()) {
                    System.out.println(dia);
                }
        }
    }
}
