package com.sneakerstock.view;

import com.sneakerstock.dao.ClienteDAO;
import com.sneakerstock.dao.ProductoDAO;
import com.sneakerstock.dao.VentaDAO;
import com.sneakerstock.model.Producto;
import com.sneakerstock.model.Venta;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class DashboardWindow extends JFrame {

    private ProductoDAO productoDAO;

    private ClienteDAO clienteDAO;

    private VentaDAO ventaDAO;

    public DashboardWindow(){

        productoDAO = new ProductoDAO();

        clienteDAO = new ClienteDAO();

        ventaDAO = new VentaDAO();

        setTitle("Dashboard");

        setSize(1200,750);

        setLocationRelativeTo(null);

        setLayout(null);

        getContentPane().setBackground(
                new Color(24,24,24)
        );



        JLabel titulo =
                new JLabel("Dashboard Empresarial");

        titulo.setForeground(Color.WHITE);

        titulo.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        34
                )
        );

        titulo.setBounds(40,25,500,50);

        add(titulo);



        int totalProductos =
                productoDAO.obtenerProductos().size();

        int totalClientes =
                clienteDAO.obtenerClientes().size();

        int totalVentas =
                ventaDAO.obtenerVentas().size();

        double ingresos = 0;

        List<Venta> ventas =
                ventaDAO.obtenerVentas();

        for(Venta v : ventas){

            ingresos += v.getTotal();

        }

        int stockBajo = 0;

        List<Producto> productos =
                productoDAO.obtenerProductos();

        for(Producto p : productos){

            if(p.getStock() <= 5){

                stockBajo++;

            }

        }



        JPanel card1 =
                crearCard(
                        "Productos",
                        String.valueOf(totalProductos),
                        new Color(70,130,255)
                );

        card1.setBounds(40,110,240,170);

        add(card1);

        JPanel card2 =
                crearCard(
                        "Clientes",
                        String.valueOf(totalClientes),
                        new Color(255,140,70)
                );

        card2.setBounds(320,110,240,170);

        add(card2);

        JPanel card3 =
                crearCard(
                        "Ventas",
                        String.valueOf(totalVentas),
                        new Color(0,200,140)
                );

        card3.setBounds(600,110,240,170);

        add(card3);

        JPanel card4 =
                crearCard(
                        "Ingresos",
                        ingresos + " €",
                        new Color(180,70,255)
                );

        card4.setBounds(880,110,240,170);

        add(card4);



        JPanel stockPanel =
                new JPanel();

        stockPanel.setLayout(null);

        stockPanel.setBackground(
                new Color(35,35,35)
        );

        stockPanel.setBounds(40,340,500,250);

        stockPanel.setBorder(
                BorderFactory.createLineBorder(
                        new Color(60,60,60),
                        2
                )
        );

        JLabel stockTitulo =
                new JLabel("⚠ Control de Stock");

        stockTitulo.setForeground(Color.WHITE);

        stockTitulo.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        24
                )
        );

        stockTitulo.setBounds(25,20,300,40);

        stockPanel.add(stockTitulo);

        JLabel stockInfo =
                new JLabel(

                        "Productos con stock bajo: "
                                + stockBajo

                );

        stockInfo.setForeground(
                new Color(255,120,120)
        );

        stockInfo.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        22
                )
        );

        stockInfo.setBounds(25,90,400,40);

        stockPanel.add(stockInfo);

        JLabel stockDesc =
                new JLabel(

                        "Revisa inventario y realiza reposición."

                );

        stockDesc.setForeground(
                Color.LIGHT_GRAY
        );

        stockDesc.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        16
                )
        );

        stockDesc.setBounds(25,145,420,30);

        stockPanel.add(stockDesc);

        add(stockPanel);



        JPanel actividadPanel =
                new JPanel();

        actividadPanel.setLayout(null);

        actividadPanel.setBackground(
                new Color(35,35,35)
        );

        actividadPanel.setBounds(620,340,500,250);

        actividadPanel.setBorder(
                BorderFactory.createLineBorder(
                        new Color(60,60,60),
                        2
                )
        );

        JLabel actividadTitulo =
                new JLabel("Actividad del Sistema");

        actividadTitulo.setForeground(
                Color.WHITE
        );

        actividadTitulo.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        24
                )
        );

        actividadTitulo.setBounds(25,20,350,40);

        actividadPanel.add(actividadTitulo);

        JLabel actividad1 =
                crearTextoActividad(
                        "✔ Ventas registradas correctamente"
                );

        actividad1.setBounds(25,90,400,30);

        actividadPanel.add(actividad1);

        JLabel actividad2 =
                crearTextoActividad(
                        "✔ Gestión de clientes activa"
                );

        actividad2.setBounds(25,130,400,30);

        actividadPanel.add(actividad2);

        JLabel actividad3 =
                crearTextoActividad(
                        "✔ Sistema funcionando correctamente"
                );

        actividad3.setBounds(25,170,450,30);

        actividadPanel.add(actividad3);

        add(actividadPanel);

        setVisible(true);

    }



    private JPanel crearCard(

            String titulo,

            String valor,

            Color color

    ){

        JPanel panel =
                new JPanel();

        panel.setLayout(null);

        panel.setBackground(
                new Color(35,35,35)
        );

        panel.setBorder(
                BorderFactory.createLineBorder(
                        color,
                        3
                )
        );

        JLabel lblTitulo =
                new JLabel(titulo);

        lblTitulo.setForeground(
                Color.WHITE
        );

        lblTitulo.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        22
                )
        );

        lblTitulo.setBounds(20,20,200,40);

        panel.add(lblTitulo);

        JLabel lblValor =
                new JLabel(valor);

        lblValor.setForeground(color);

        lblValor.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        34
                )
        );

        lblValor.setBounds(20,85,200,50);

        panel.add(lblValor);

        return panel;

    }



    private JLabel crearTextoActividad(
            String texto
    ){

        JLabel label =
                new JLabel(texto);

        label.setForeground(
                Color.LIGHT_GRAY
        );

        label.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        18
                )
        );

        return label;

    }

}