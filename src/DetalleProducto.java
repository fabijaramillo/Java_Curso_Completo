public class DetalleProducto {

    public static void main(String[] args) {

        // Detalle del Producto
        System.out.println(" *** Tienda en Linea (Detalle de un Producto) ***");

        String nombreProducto = "arroz";
        double precioProducto = 1000.50;
        int cantidadDisponible = 15;
        boolean disponibleVenta = true;

        // Imprimir el Detalle del producto

        System.out.println("nombreProducto = " + nombreProducto);
        System.out.println("PrecioProducto = " + precioProducto);
        System.out.println("cantidadDdisponible = " + cantidadDisponible);
        System.out.println("disponibleVenta = " + disponibleVenta);


        // Modificar los Valores
        nombreProducto = "Azucar";
        precioProducto = 2000.50;
        cantidadDisponible = 30;
        disponibleVenta = false;

        System.out.println(); // Salto de Linea
        System.out.println("nombreProducto = " + nombreProducto);
        System.out.println("PrecioProducto = " + precioProducto);
        System.out.println("cantidadDdisponible = " + cantidadDisponible);
        System.out.println("disponibleVenta = " + disponibleVenta);
    }

}
