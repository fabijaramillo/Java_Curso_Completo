public class IndiceCadena {
    public static void main(String[] args) {
        //Manejo de indices en una cadena

        var cadena1 = "Hola Mundo";




        //Recuperar el primer carater
        var primerCaracter = cadena1.charAt(0); //Recuperar el caracter de 'H'
        System.out.println("primerCaracter = " + primerCaracter);


        //Vamos a recuperar el  ultomo caracter (en la posicion 9)
        var cadena2 = "Hola Mundo";
         var ultimoCaracter = cadena2.charAt(9);
         System.out.println("ultimoCaracter = " + ultimoCaracter);



        //Vamos a recuperar el  ultomo caracter (en la posicion 5)
        var cadena3 = "Hola Mundo";
        var mitadCaracter = cadena3.charAt(5);
        System.out.println("mitadCaracter = " + mitadCaracter);
         

   }
   
}
