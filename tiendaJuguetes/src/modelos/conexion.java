package modelos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conexion {

    public Connection connex;

    public conexion() {
        conectar();
    }

    public boolean conectar() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            this.connex = DriverManager.getConnection("jdbc:mysql://localhost:3306/juguetes", "root", "");
            return true;
        } catch (ClassNotFoundException | SQLException e) {
            return false;
        }
    }
}
