package modelos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class productoDAO {
    
    public Connection connex;
    public conexion objconex;
    
    public productoDAO() throws SQLException {
        this.objconex = new conexion();
    }
    
    public void consultarProducto() throws SQLException {
        String textoSql = "SELECT * FROM producto;";
        
        this.connex = this.objconex.connex;
        
        if (this.connex == null) {
            System.out.println("Error: No hay conexión a la base de datos.");
            return;
        }
        
        PreparedStatement consultaSql = this.connex.prepareStatement(textoSql);
        ResultSet rs = consultaSql.executeQuery();
        
        while (rs.next()) {
            productoModelo prod = new productoModelo(rs.getString("id_producto"), rs.getString("nom_producto"));
            System.out.println(prod.verInof());
        }
    }

    public void guardarProducto(productoModelo objProdModelo) throws SQLException {
        String textoSql = "INSERT INTO producto (id_producto, nom_producto) VALUES (?, ?)";
        
        this.connex = this.objconex.connex;
        
        if (this.connex == null) {
            System.out.println("Error: No hay conexión a la base de datos.");
            return;
        }
        
        PreparedStatement insertSql = this.connex.prepareStatement(textoSql);
        insertSql.setString(1, objProdModelo.getId_producto());
        insertSql.setString(2, objProdModelo.getNom_producto());
        insertSql.executeUpdate();
        System.out.println("Producto guardado exitosamente.");
    }

    public productoModelo consultarProductoPorId(String id) throws SQLException {
        String textoSql = "SELECT * FROM producto WHERE id_producto = ?;";
        
        this.connex = this.objconex.connex;
        
        if (this.connex == null) {
            System.out.println("Error: No hay conexión a la base de datos.");
            return null;
        }
        
        PreparedStatement consultaSql = this.connex.prepareStatement(textoSql);
        consultaSql.setString(1, id);
        ResultSet rs = consultaSql.executeQuery();
        
        if (rs.next()) {
            productoModelo prod = new productoModelo(rs.getString("id_producto"), rs.getString("nom_producto"));
            return prod;
        }
        
        return null;  
    }
}