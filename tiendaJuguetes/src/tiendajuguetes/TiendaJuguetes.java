package tiendajuguetes;

import java.sql.SQLException;
import modelos.productoDAO;
import modelos.productoModelo;

public class TiendaJuguetes {

    public static void main(String[] args) throws SQLException {

        productoDAO objProductoDAO = new productoDAO();
        
        // Creamos un nuevo producto de ejemplo
        productoModelo nuevoProducto = new productoModelo("JUG01", "Pelota de Futbol");
        
        // Guardamos el producto en la base de datos
        objProductoDAO.guardarProducto(nuevoProducto);
        
        System.out.println("\n--- Lista de productos actualizada ---");
        // Consultamos todos los productos para comprobar que se guardó
        objProductoDAO.consultarProducto();
        
    }
}
