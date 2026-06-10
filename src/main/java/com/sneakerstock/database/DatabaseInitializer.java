package com.sneakerstock.database;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseInitializer {

    public static void inicializarBaseDeDatos() {

        try {

            Connection conn = Conexion.conectar();

            Statement stmt = conn.createStatement();


            String productos =

                    "CREATE TABLE IF NOT EXISTS productos (" +
                            "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                            "nombre TEXT," +
                            "categoria TEXT," +
                            "precio REAL," +
                            "stock INTEGER" +
                            ")";


            String clientes =

                    "CREATE TABLE IF NOT EXISTS clientes (" +
                            "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                            "nombre TEXT," +
                            "telefono TEXT," +
                            "correo TEXT," +
                            "puntos INTEGER DEFAULT 0," +
                            "gastado_total REAL DEFAULT 0" +
                            ")";


            String ventas =

                    "CREATE TABLE IF NOT EXISTS ventas (" +
                            "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                            "cliente_id INTEGER," +
                            "producto_id INTEGER," +
                            "cantidad INTEGER," +
                            "total REAL" +
                            ")";


            String usuarios =

                    "CREATE TABLE IF NOT EXISTS usuarios (" +
                            "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                            "username TEXT UNIQUE," +
                            "password TEXT," +
                            "rol TEXT" +
                            ")";

            stmt.execute(productos);

            stmt.execute(clientes);

            stmt.execute(ventas);

            stmt.execute(usuarios);


            String admin =

                    "INSERT OR IGNORE INTO usuarios(username,password,rol) " +
                            "VALUES('admin','admin123','ADMIN')";

            stmt.execute(admin);


            String empleado =

                    "INSERT OR IGNORE INTO usuarios(username,password,rol) " +
                            "VALUES('empleado','empleado123','EMPLEADO')";

            stmt.execute(empleado);

            System.out.println("Base de datos inicializada.");

        }

        catch (SQLException e) {

            e.printStackTrace();

        }

    }

}