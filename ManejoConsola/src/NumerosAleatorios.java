import java.util.Random;

public class NumerosAleatorios {
    public static void main(String[] args) {
        System.out.println("*** Numeros Aleatorios ***");
        var random = new Random();


        //GENERAR UN NUMERO ALEATORIO ENTRE 0 Y 9
        var numeroAleatorio = random.nextInt(10);
        System.out.println("numeroAleatorio entre 0 y 9 = " + numeroAleatorio);


        //GENERAR UN NUMERO ALEATORIO ENTRE 1 Y 10
        numeroAleatorio = random.nextInt(10) + 1;
        System.out.println("numeroAleatorio entre 1 y 10 = " + numeroAleatorio);

        //GENERAR UN NUMERO FLOTANTE ENTRE 0.0 Y 1.0
        var flotanteAleatorio = random.nextFloat();
        System.out.println("flotanteAleatorio = " + flotanteAleatorio);

        // simular el lanzamiento de un dado (1 y 6 )
        var dado = random.nextInt(6) +1;
        System.out.println("Resultado de lanzar el dado = " + dado);

    }

    
    }
