/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ConexionBD;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author andre_3e6xvb2
 */
public class Conexion {
    private static final String URL = "jdbc:postgresql://1.pgsqlserver.com:5432/gamabasis_facturacion";
    private static final String USER = "gamabasis_facturacion";
    private static final String PASSWORD = "Progra22026*";

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
