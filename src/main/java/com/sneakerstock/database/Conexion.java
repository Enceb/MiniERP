package com.sneakerstock.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String URL = "jdbc:sqlite:sneakerstock.db";

    public static Connection conectar() {

        try {
            Connection conn = DriverManager.getConnection(URL);
            System.out.println("Conexión a SQLite establecida.");
            return conn;

        } catch (SQLException e) {

            System.out.println("Error al conectar con la base de datos.");
            e.printStackTrace();
            return null;

        }

    }
}