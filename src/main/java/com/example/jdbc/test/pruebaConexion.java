package com.example.jdbc.test;

import com.example.usuarioapp.util.ConexionDB;
import java.sql.Connection;
import java.sql.SQLException;

public class pruebaConexion {
    public static void main(String[] args) {
        try {
            Connection conn = ConexionDB.obtenerConexion();
            if (conn != null) {
                System.out.println("✅ Conexión exitosa a la base de datos.");
                conn.close(); // Cierra la conexión después de probar
            } else {
                System.out.println("⚠️ La conexión es nula.");
            }
        } catch (SQLException e) {
            System.out.println("❌ Error al conectar: " + e.getMessage());
        }
    }
}
