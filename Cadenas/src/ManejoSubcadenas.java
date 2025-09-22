public class ManejoSubcadenas {
    public static void main(String[] args) {
        //tema de subcadenas
        var cadena1 = "Hola Mundo";
        System.out.println("cadena1 = " + cadena1);

        // subcadena

        var subcadena1 = cadena1.substring(0, 4);
        System.out.println("subcadena1 = " + subcadena1);


        var cadena2 = "Hola Mundo";
        System.out.println("cadena1 = " + cadena1);

        // llamar la subcadena "Mundo"

        var subcadena2 = cadena1.substring(5, 10);
        System.out.println("subcadena2 = " + subcadena2);

    }

}
