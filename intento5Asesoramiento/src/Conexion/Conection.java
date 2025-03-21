/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conection {
    // Datos de conexión
    private final String url = "jdbc:mysql://localhost:3306/asesorianutricional"; 
    private final String user = "root"; // Tu usuario de MySQL
    private final String password = "123456"; // Tu contraseña de MySQL

    public Connection conectar() {
        Connection cn = null;
        try {
            // Cargar el driver de MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Establecer la conexión con la base de datos
            cn = DriverManager.getConnection(url, user, password);
            System.out.println("Conexion establecida");
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Error en la conexion: " + e.getMessage());
        }
        return cn;
    }
}

