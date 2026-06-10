package com.sneakerstock.dao;

import com.sneakerstock.database.Conexion;
import com.sneakerstock.model.Producto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

    public boolean insertarProducto(Producto producto){

        String sql=
                "INSERT INTO productos(nombre,categoria,precio,stock) VALUES(?,?,?,?)";

        try{

            Connection conn=Conexion.conectar();

            PreparedStatement stmt=
                    conn.prepareStatement(sql);

            stmt.setString(1,producto.getNombre());
            stmt.setString(2,producto.getCategoria());
            stmt.setDouble(3,producto.getPrecio());
            stmt.setInt(4,producto.getStock());

            stmt.executeUpdate();

            return true;

        }catch(SQLException e){

            e.printStackTrace();

            return false;
        }

    }


    public List<Producto> obtenerProductos(){

        List<Producto> lista=new ArrayList<>();

        String sql="SELECT * FROM productos";

        try{

            Connection conn=Conexion.conectar();

            Statement stmt=conn.createStatement();

            ResultSet rs=stmt.executeQuery(sql);

            while(rs.next()){

                Producto p=new Producto();

                p.setId(rs.getInt("id"));
                p.setNombre(rs.getString("nombre"));
                p.setCategoria(rs.getString("categoria"));
                p.setPrecio(rs.getDouble("precio"));
                p.setStock(rs.getInt("stock"));

                lista.add(p);

            }

        }catch(SQLException e){

            e.printStackTrace();
        }

        return lista;

    }


    public boolean actualizarProducto(Producto producto){

        String sql=
                "UPDATE productos SET nombre=?,categoria=?,precio=?,stock=? WHERE id=?";

        try{

            Connection conn=Conexion.conectar();

            PreparedStatement stmt=
                    conn.prepareStatement(sql);

            stmt.setString(1,producto.getNombre());
            stmt.setString(2,producto.getCategoria());
            stmt.setDouble(3,producto.getPrecio());
            stmt.setInt(4,producto.getStock());
            stmt.setInt(5,producto.getId());

            stmt.executeUpdate();

            return true;

        }catch(SQLException e){

            e.printStackTrace();

            return false;
        }

    }


    public boolean eliminarProducto(int id){

        String sql=
                "DELETE FROM productos WHERE id=?";

        try{

            Connection conn=Conexion.conectar();

            PreparedStatement stmt=
                    conn.prepareStatement(sql);

            stmt.setInt(1,id);

            stmt.executeUpdate();

            return true;

        }catch(SQLException e){

            e.printStackTrace();

            return false;
        }

    }


    public void descontarStock(int idProducto,int cantidad){

        String sql=
                "UPDATE productos SET stock=stock-? WHERE id=?";

        try{

            Connection conn=Conexion.conectar();

            PreparedStatement stmt=
                    conn.prepareStatement(sql);

            stmt.setInt(1,cantidad);

            stmt.setInt(2,idProducto);

            stmt.executeUpdate();

        }catch(SQLException e){

            e.printStackTrace();
        }

    }

}