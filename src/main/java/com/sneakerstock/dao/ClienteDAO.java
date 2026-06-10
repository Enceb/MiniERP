package com.sneakerstock.dao;

import com.sneakerstock.database.Conexion;
import com.sneakerstock.model.Cliente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    public boolean insertarCliente(Cliente cliente){

        String sql=
                "INSERT INTO clientes(nombre,telefono,correo,puntos,gastado_total) VALUES(?,?,?,?,?)";

        try{

            Connection conn=
                    Conexion.conectar();

            PreparedStatement stmt=
                    conn.prepareStatement(sql);

            stmt.setString(
                    1,
                    cliente.getNombre()
            );

            stmt.setString(
                    2,
                    cliente.getTelefono()
            );

            stmt.setString(
                    3,
                    cliente.getCorreo()
            );

            stmt.setInt(
                    4,
                    0
            );

            stmt.setDouble(
                    5,
                    0
            );

            stmt.executeUpdate();

            return true;

        }

        catch(SQLException e){

            e.printStackTrace();

            return false;

        }

    }


    public List<Cliente> obtenerClientes(){

        List<Cliente> lista=
                new ArrayList<>();

        String sql=
                "SELECT * FROM clientes";

        try{

            Connection conn=
                    Conexion.conectar();

            Statement stmt=
                    conn.createStatement();

            ResultSet rs=
                    stmt.executeQuery(sql);

            while(rs.next()){

                Cliente c=
                        new Cliente();

                c.setId(
                        rs.getInt("id")
                );

                c.setNombre(
                        rs.getString("nombre")
                );

                c.setTelefono(
                        rs.getString("telefono")
                );

                c.setCorreo(
                        rs.getString("correo")
                );

                c.setPuntos(
                        rs.getInt("puntos")
                );

                c.setGastadoTotal(
                        rs.getDouble("gastado_total")
                );

                lista.add(c);

            }

        }

        catch(SQLException e){

            e.printStackTrace();

        }

        return lista;

    }


    public void actualizarCompra(
            int clienteId,
            double total
    ){

        String sql=

                "UPDATE clientes SET " +
                        "puntos=puntos + ?, " +
                        "gastado_total=gastado_total + ? " +
                        "WHERE id=?";

        try{

            Connection conn=
                    Conexion.conectar();

            PreparedStatement stmt=
                    conn.prepareStatement(sql);

            int puntos=
                    (int)(total/10);

            stmt.setInt(
                    1,
                    puntos
            );

            stmt.setDouble(
                    2,
                    total
            );

            stmt.setInt(
                    3,
                    clienteId
            );

            stmt.executeUpdate();

        }

        catch(SQLException e){

            e.printStackTrace();

        }

    }


    public boolean eliminarCliente(
            int id
    ){

        String sql=
                "DELETE FROM clientes WHERE id=?";

        try{

            Connection conn=
                    Conexion.conectar();

            PreparedStatement stmt=
                    conn.prepareStatement(sql);

            stmt.setInt(
                    1,
                    id
            );

            stmt.executeUpdate();

            return true;

        }

        catch(SQLException e){

            e.printStackTrace();

            return false;

        }

    }

}