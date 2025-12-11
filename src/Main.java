import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        // 1) FOR: imprimir del 1 al 20

        System.out.println(" FOR: del 1 al 20");

        for (int i = 1; i <= 20; i++) {
            System.out.println("Número: " + i);
        }



        // 2) WHILE: cuenta regresiva

        System.out.println("\nWHILE: cuenta regresiva de 10 a 1");

        int contador = 10;

        while (contador >= 1) {
            System.out.println("Cuenta regresiva: " + contador);
            contador--;
        }

        System.out.println("Fin");



        // 3) DO-WHILE: menú
        System.out.println("\nDO-WHILE: menú");

        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\nMENÚ");
            System.out.println("1. Saludar");
            System.out.println("2. Mostrar ayuda");
            System.out.println("3. Salir");
            System.out.print("Elige una opción: ");

            opcion = scanner.nextInt();

            if (opcion == 1) {
                System.out.println("Hola! Bienvenida/o al menú");
            } else if (opcion == 2) {
                System.out.println("Esta es una ayuda del menú.");
            } else if (opcion == 3) {
                System.out.println("Saliendo del menú...");
            } else {
                System.out.println("Opción inválida, intenta de nuevo.");
            }

        } while (opcion != 3);


        // 4) FOREACH: recorrer arreglo

        System.out.println("\nFOREACH: lista de nombres");

        String[] nombres = {"Naiobi", "Chester", "Valentín", "Cecilia"};

        for (String nombre : nombres) {
            System.out.println("Nombre: " + nombre);
        }

        scanner.close();
    }
}


