public class TipoVar {

    public static void main(String[] args) {
        System.out.println("*** Uso de var en Java ***");
        //Sin uso de Var
        String nombre1 = "Juan";
        System.out.println("nombre1 = " + nombre1);
        // Con el Uso de Var

        var nombre2 = "Carlos";
        System.out.println("nombre2 = " + nombre2);
        // Definir otras variables usando

        var edad = 30;
        System.out.println("edad = " + edad);

        var sueldo = 5000.5F; // Se infiere de tipo float
        var esCasado = false; // Se infiere tipo boolean
        esCasado = true;
        // esCasado = "No"; No podemos asignar un tipo distinto

        // Se debe definir su valor
        //var precio; esto lanza un error, tenemos qasignar un error un valor
        //precio = 10;

        // Se debe poder inferir el tipo de dato
        //var apellido = null;  no se puede inferir el tipo de dato



    }
}
