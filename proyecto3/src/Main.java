import proyecto3.Tarea;
import java.util.Scanner;
import proyecto3.*;

public class Main {

    public static void main(String[] args) {
        
        int numHilos = 6;
        GestorTareas gestor = new GestorTareas(numHilos);
        Scanner scanner = new Scanner(System.in);

        System.out.println("Sistema de tareas iniciado.");
        System.out.println("Escribe 'salir' para terminar.");

        while (true) {
            System.out.println("Ingrese nombre de la tarea: ");
            String nombre = scanner.nextLine();

            if (nombre.equalsIgnoreCase("salir")) {
                break;
            }

            System.out.println("Observación:");
            String obs = scanner.nextLine();
            System.out.println("duracion");
            int duracion = scanner.nextInt();

            Tarea tarea = new Tarea(nombre,duracion,obs);
            gestor.agregarTarea(tarea);

            System.out.println("Tarea agregada y ejecutándose...");
        }

        gestor.cerrar();
        System.out.println("Sistema finalizado.");
    }
}