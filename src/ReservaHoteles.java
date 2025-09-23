public class ReservaHoteles {

    public static void main(String[] args) {
        System.out.println(" Sustema de Reserva de Hoteles");

        //definir las variables
        var nombreCliente = " Miguel Flores";
        var diaEstancia = 7;
        var tarifaDiaria = 1300.00;
        var tieneVistaAlMar = true;


        //Mostrar el detalle de la Reserva
        System.out.println("nombreCliente = " + nombreCliente);
        System.out.println("diaEstancia = " + diaEstancia);
        System.out.println("tarifaDiaria = " + tarifaDiaria);
        System.out.println("tieneVistaAlMar = " + tieneVistaAlMar);

        //MODIFICACIONES
        diaEstancia= 5;
        tarifaDiaria = 900.00;
        tieneVistaAlMar = false;

        // Mostrar el detalle de la reserva

        System.out.println();
        System.out.println("Nuevos datos de la Reservacion");
        System.out.println("nombreCliente = " + nombreCliente);
        System.out.println("diaEstancia = " + diaEstancia);
        System.out.println("tarifaDiaria = " + tarifaDiaria);
        System.out.println("tieneVistaAlMar = " + tieneVistaAlMar);



    }



}
