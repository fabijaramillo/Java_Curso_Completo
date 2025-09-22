public class BusquedadeSubcadenas {
    public static void main(String[] args) {
        // Buscar Subcadenas
        // indexOf - Devuelve el indice de la primera aparicion de la subcadena

        var cadena1 = "Hola Mundo";
        // subcadena a buscar "Hola"
        var indice1 = cadena1.indexOf("Hola");
        System.out.println("indice1 = " + indice1);
        //lastIndexOf de Mundo\
        var indice2 = cadena1.indexOf("Mundo");
        System.out.println("indice2 = " + indice2);

        // subcadena no encontrada devuelve -1

        var indice3 = cadena1.indexOf("Java");
        System.out.println("indice3 = " + indice3);
    }
}
