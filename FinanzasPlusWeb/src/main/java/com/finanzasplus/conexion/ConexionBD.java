
package com.finanzasplus.conexion;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionBD {

    public static Connection conectar() {

        Connection conexion = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            conexion = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/finanzasplus",
                "root",
                "adrian8787"
            );

        } catch (Exception e) {
            System.out.println("Error de conexion: " + e.getMessage());
        }

        return conexion;
    }
}
