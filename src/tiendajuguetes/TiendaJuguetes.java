package tiendajuguetes;

import java.sql.SQLException;
import modelos.productoDAO;
import modelos.productoModelo;

public class TiendaJuguetes {

    public static void main(String[] args) throws SQLException {

        productoDAO objProductoDAO = new productoDAO();
        
      
        productoModelo nuevoProducto = new productoModelo("JUG01", "Pelota de Futbol");
        
       
        objProductoDAO.guardarProducto(nuevoProducto);
        
        System.out.println("\n--- Lista de productos actualizada ---");
        
        objProductoDAO.consultarProducto();
        
    }
}
