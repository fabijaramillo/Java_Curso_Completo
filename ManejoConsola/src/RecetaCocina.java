import java.util.Scanner;

public class RecetaCocina {

    public static void main(String[] args) {
        var consola = new Scanner(System.in);

        System.out.println("*** Recetas de Cocina***");
        //Nombre pasta
        System.out.println("Nombre de la pasta:");
        var nombreReceta = consola.nextLine();

        // ingresa los ingredientes
        System.out.println("ingresa los ingredientes");
        var ingredientes = consola.nextLine();

        //tiempo de preparacion
        System.out.println("ingresa el tiempo de preparacion");
        var tiempoPreparacion = Integer.parseInt(consola.nextLine());

        //ingresa la dificultad
        System.out.println("Ingresa la  (Facil/Medio/Dificil");
        var dificultadPreparacion = consola.nextLine();


        //Imprimir los valores de la receta
        System.out.println("\n--- Receta de Cocina---");
        System.out.println("\tNombre receta: " + nombreReceta);
        System.out.println("\tIngredientes: " + ingredientes);
        System.out.println("\tTiempo de preparacion: " + tiempoPreparacion + " minutos");
        System.out.println("\tDificultad: " + dificultadPreparacion);



    }

}
