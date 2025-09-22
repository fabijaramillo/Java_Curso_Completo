import java.util.Locale;

public class MetodosdeCadenas {
    public static void main(String[] args) {
        // metodo de cadenas
        var cadena1 = "Hola Mundo";


        // Obtener el largo de una Cadena
        var longitud = cadena1.length();
        System.out.println("longitud = " + longitud);

        // reemplazar caracteres
        var nuevaCadena = cadena1.replace('o', 'a');
        System.out.println("nuevaCadena = " + nuevaCadena);
        // Convertir a mayusculas
        var mayusculas = cadena1.toUpperCase();
        System.out.println("mayusculas = " + mayusculas);

        // Convertir  a minusculas
        System.out.println("minusculas = " + cadena1.toLowerCase());

        // Eliminar espacios y al final
        var cadena2 = "leo Reyes     ";
        System.out.println("cadena2 con espacios= " + cadena2);
        System.out.println("cadena2 sin espacios = " + cadena2.trim());

    }
}

