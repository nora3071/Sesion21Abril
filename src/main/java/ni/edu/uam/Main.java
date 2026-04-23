package ni.edu.uam;

import ni.edu.uam.modelos.Producto;
import ni.edu.uam.servicios.ProductoServicio;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        ProductoServicio productos = new ProductoServicio();


        productos.agregarProducto("Cafe", 40, 3);
        productos. agregarProducto("Pan con mantequilla y jalea ", 60, 3);

        System.out.println("Factura");
        System.out.println(productos.getProductos());
        System.out.println("Total pagar " + productos.getMonto());

    }
}
