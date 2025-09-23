public class NumerosInversos {
    public static void main(String[] args) {
        System.out.println("*** Numeros Inversos ***");

        //DEFINIMOS LA VARIABLE CONTADOR //
        var contador = 10;
        //abrimops el ciclo do-while//

        do{
            //mandamos a imprimir la variable de contador//
            System.out.print(contador-- + " ");
        //LA CONDICION QUE SEA MAYOR QUE CERO
        } while (contador > 0);

    }

}
