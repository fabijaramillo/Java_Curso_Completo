public class TiposDatos {
    public static void main(String[] args) {
        //Tipos de Datos java
        // Enteros
        byte tipoByte = 127;
        System.out.println("tipoByte = " + tipoByte);
        short tipoShort = (short) 32000;
        System.out.println("tipoShort = " + tipoShort );
        int tipoInt = 2147483647;
        System.out.println("tipoInt = " + tipoInt);
        long tipoLong = 987654321098765432L;  // L o l para indicar tipo long
        System.out.println("tipoLong = " + tipoLong);

        // Punto flotante

        float tipoFloat = 3.14F; // F o f para indicar tipo float soporta  32bits
        System.out.println("tipoFloat = " + tipoFloat);
        double tipoDouble = 3.1315D; // D o d para indicar tipo double soporta  64  bits
        System.out.println("tipoDouble = " + tipoDouble);

        //Caracter
        char tipoChar = 'A'; //caracteres del juego unicode
        tipoChar = 65;
        System.out.println("tipoChar = " + tipoChar);
        tipoChar = '@';
        System.out.println("tipoChar = " + tipoChar);

        // Booleano

        boolean tipoBoolean = true;
        System.out.println("tipoBoolean = " + tipoBoolean);

        tipoBoolean = false;
        System.out.println("tipoBoolean = " + tipoBoolean);

        //Tipos object (Referencia)
        String nombre = null;
        System.out.println("nombre = " + nombre);
        nombre = "Juan Perez";
        System.out.println("nombre = " + nombre);
    }
}
