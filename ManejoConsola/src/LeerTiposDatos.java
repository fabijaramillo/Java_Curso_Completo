import java.util.Scanner;

public class LeerTiposDatos {
    public static void main(String[] args) {
        // leer distintos tipos de datos

        //leer Tipo int
        var consola = new Scanner(System.in);
        System.out.print("Ingresa tu edad:");
        var edad = consola.nextInt();
        System.out.println("edad = " + edad);


        //Leer un tipo double
        System.out.print("Ingresa tu altura:");
        var altura = consola.nextDouble();
        System.out.println("altura = " + altura);

        // consumimos el caracter de salto de linea
        consola.nextLine();
        // Leer un tipo String
        System.out.println("Ingresa tu nombre:");
        var nombre = consola.nextLine();
        System.out.println("nombre = " + nombre);
        //conversion de datos 
        System.out.println("Proporciona un valor entero: ");
       //var enteroString = consola.nextLine();
        //var entero = Integer.parseInt(enteroString);
        var entero = Integer.parseInt(consola.nextLine());

        System.out.println("entero = " + entero);
        //Tipo Flotante

        System.out.println("Proporciona un valor flotante:");
        var flotante = Float.parseFloat(consola.nextLine());
        System.out.println("flotante = " + flotante);

        //Double.parseDouble()
        //Boolean.parseBooleam()

    }
}
