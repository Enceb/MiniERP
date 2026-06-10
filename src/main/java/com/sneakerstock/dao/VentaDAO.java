package com.sneakerstock.dao;

import com.sneakerstock.database.Conexion;
import com.sneakerstock.model.Venta;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import java.util.ArrayList;
import java.util.List;

public class VentaDAO {

    public boolean registrarVenta(Venta venta){

        String sql =
                "INSERT INTO ventas(cliente_id,producto_id,cantidad,total) VALUES(?,?,?,?)";

        try{

            Connection conn =
                    Conexion.conectar();

            PreparedStatement stmt =
                    conn.prepareStatement(sql);

            stmt.setInt(
                    1,
                    venta.getClienteId()
            );

            stmt.setInt(
                    2,
                    venta.getProductoId()
            );

            stmt.setInt(
                    3,
                    venta.getCantidad()
            );

            stmt.setDouble(
                    4,
                    venta.getTotal()
            );

            stmt.executeUpdate();

            return true;

        }catch(SQLException e){

            e.printStackTrace();

            return false;

        }

    }


    public List<Venta> obtenerVentas(){

        List<Venta> lista =
                new ArrayList<>();

        String sql =
                "SELECT * FROM ventas";

        try{

            Connection conn =
                    Conexion.conectar();

            Statement stmt =
                    conn.createStatement();

            ResultSet rs =
                    stmt.executeQuery(sql);

            while(rs.next()){

                Venta v =
                        new Venta(

                                rs.getInt("cliente_id"),
                                rs.getInt("producto_id"),
                                rs.getInt("cantidad"),
                                rs.getDouble("total")

                        );

                v.setId(
                        rs.getInt("id")
                );

                lista.add(v);

            }

        }catch(SQLException e){

            e.printStackTrace();

        }

        return lista;

    }

}