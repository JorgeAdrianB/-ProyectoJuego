
package proyectojuego;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("==============================");
            System.out.println("      BIENVENIDO AL JUEGO");
            System.out.println("==============================");
            System.out.println("1. Iniciar juego");
            System.out.println("2. Ver instrucciones");
            System.out.println("3. Salir");
            System.out.print("Selecciona una opcion: ");

            opcion = entrada.nextInt();

            switch (opcion) {
                case 1:
                    Funciones.iniciarJuego();
                    break;

                case 2:
                    Funciones.mostrarInstrucciones();
                    break;

                case 3:
                    Funciones.despedida();
                    break;

                default:
                    System.out.println("Opcion no valida.");
                    break;
            }

            System.out.println();

        } while (opcion != 3);

        entrada.close();
    }
}
