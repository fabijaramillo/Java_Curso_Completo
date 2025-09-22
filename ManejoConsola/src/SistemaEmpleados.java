import java.util.Scanner;

public class SistemaEmpleados {

    public static void main(String[] args) {
        var consola = new Scanner(System.in);

        System.out.println("Sistema de Empleados");
        //Nombre del empleado
        System.out.println("Nombre del empleado:");
        var nombre = consola.nextLine();
        System.out.println("nombre = " + nombre);
        
        // edad
        System.out.println(" Ingresa tu Edad: ");
        var edad = Integer.parseInt(consola.nextLine());
        System.out.println("edad = " + edad);
         
        //Salario
        System.out.println("Salario: ");
        var salario = Double.parseDouble(consola.nextLine());
        System.out.println("salario = " + salario);
        
        //Es jefe del departamento de 
        System.out.println("Es Jefe de Departamento (true/false)? : ");
            var Departamento = Boolean.parseBoolean(consola.nextLine());
        System.out.println("Departamento = " + Departamento);


        //imprimir los valores del empleado

        System.out.println("\nDatos del Empleado");
        System.out.println("\tNombre del Empleado" + nombre);
        System.out.println("\tEdad" + edad);
        System.out.println("\tSalario" + salario);
        System.out.println("\t Es el Jefe de Departamento" + Departamento);

    }


    
    
}
