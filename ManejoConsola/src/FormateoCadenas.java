public class FormateoCadenas {
    public static void main(String[] args) {
        System.out.println("**Formateo de Cadenas ***");
        var nombre = "mathias";
        var edad= 35;
        var salario = 21000.50;

        //String.format
        var mensaje = String.format("Nombre: %s, edad: %d, Salario: %.2f ", nombre, edad, salario);
        System.out.println(mensaje);


        // Metodo printf
        System.out.printf("Nombre: %s, edad: %d, Salario: %.2f ", nombre, edad, salario);

        var numeroEmpleado = 12;
        // Formateo con text block
        mensaje = """
                %nDetalle Persona:\s 
                ----------------
                \tNombre: %s
                \tNo. Empleado : %d
                \tEdad: %d años
                \tSalario: $%.2f
                """.formatted(nombre, edad, salario);
        System.out.println("mensaje = " + mensaje);
    }
}
