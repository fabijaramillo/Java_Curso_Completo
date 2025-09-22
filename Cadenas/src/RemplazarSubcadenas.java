public class RemplazarSubcadenas {
    public static void main(String[] args) {
        //Reemplezar subcadenas
        var cadena = "Hola Mundo";
        System.out.println("cadena original = " + cadena);
        //Reemplazar "Mundo" por "a todos"
        var nuevaCadena = cadena.replace("Mundo", "a todos");
        System.out.println("nuevaCadena = " + nuevaCadena);

        // Reeemplazar "Hola" por "Adios"
        nuevaCadena = cadena.replace("Hola", "Saludos");
        System.out.println("nuevaCadena = " + nuevaCadena);

    }
}
