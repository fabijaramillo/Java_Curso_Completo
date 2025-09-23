public class NumerosImpares {
    public static void main(String[] args) {
        System.out.println("*** Numeros Impares ***");
        var contador = 0;

        do{
            // Revisamos si es un numero impar
            if (contador % 2 !=0)
            System.out.print(contador + " ");
            contador++;
        } while (contador <= 20);
    }
}
