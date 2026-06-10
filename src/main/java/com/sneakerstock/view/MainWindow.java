package com.sneakerstock.view;

import com.sneakerstock.model.Usuario;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class MainWindow extends JFrame {

    private Usuario usuario;

    public MainWindow(Usuario usuario){

        this.usuario = usuario;

        setTitle("MiniERP");

        setSize(1400,850);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout());



        JPanel sidebar =
                new JPanel();

        sidebar.setPreferredSize(
                new Dimension(260,850)
        );

        sidebar.setBackground(
                new Color(18,18,18)
        );

        sidebar.setLayout(null);



        JLabel logo =
                new JLabel("MiniERP");

        logo.setForeground(
                new Color(0,220,150)
        );

        logo.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        34
                )
        );

        logo.setBounds(40,40,200,40);

        sidebar.add(logo);

        JLabel subtitulo =
                new JLabel("Business Manager");

        subtitulo.setForeground(
                Color.LIGHT_GRAY
        );

        subtitulo.setBounds(42,80,200,20);

        sidebar.add(subtitulo);



        JPanel userPanel =
                new JPanel();

        userPanel.setLayout(null);

        userPanel.setBackground(
                new Color(30,30,30)
        );

        userPanel.setBounds(20,140,210,90);

        JLabel usuarioLabel =
                new JLabel("👤 " + usuario.getUsername());

        usuarioLabel.setForeground(
                Color.WHITE
        );

        usuarioLabel.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        18
                )
        );

        usuarioLabel.setBounds(20,15,170,25);

        userPanel.add(usuarioLabel);

        JLabel rolLabel =
                new JLabel("Rol: " + usuario.getRol());

        rolLabel.setForeground(
                new Color(180,180,180)
        );

        rolLabel.setBounds(20,45,150,20);

        userPanel.add(rolLabel);

        sidebar.add(userPanel);



        JButton btnDashboard =
                crearBoton("Dashboard");

        btnDashboard.setBounds(20,280,210,50);

        sidebar.add(btnDashboard);

        JButton btnProductos =
                crearBoton("Productos");

        btnProductos.setBounds(20,350,210,50);

        sidebar.add(btnProductos);

        JButton btnClientes =
                crearBoton("Clientes");

        btnClientes.setBounds(20,420,210,50);

        sidebar.add(btnClientes);

        JButton btnVentas =
                crearBoton("Ventas");

        btnVentas.setBounds(20,490,210,50);

        sidebar.add(btnVentas);

        JButton btnHistorial =
                crearBoton("Historial");

        btnHistorial.setBounds(20,560,210,50);

        sidebar.add(btnHistorial);

        JButton btnSalir =
                crearBoton("Cerrar sesión");

        btnSalir.setBounds(20,700,210,50);

        sidebar.add(btnSalir);

        add(sidebar,BorderLayout.WEST);



        JPanel centro =
                new JPanel();

        centro.setBackground(
                new Color(28,28,28)
        );

        centro.setLayout(null);

        JLabel titulo =
                new JLabel(

                        "Bienvenido a MiniERP"

                );

        titulo.setForeground(
                Color.WHITE
        );

        titulo.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        42
                )
        );

        titulo.setBounds(70,70,600,50);

        centro.add(titulo);

        JLabel descripcion =
                new JLabel(

                        "Sistema de gestión empresarial y control de stock"

                );

        descripcion.setForeground(
                Color.LIGHT_GRAY
        );

        descripcion.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        22
                )
        );

        descripcion.setBounds(70,130,700,40);

        centro.add(descripcion);



        JPanel card1 =
                crearCard(

                        "Productos",

                        "Gestiona inventario y stock"

                );

        card1.setBounds(70,240,300,170);

        centro.add(card1);

        JPanel card2 =
                crearCard(

                        "👥 Clientes",

                        "Administra clientes y puntos"

                );

        card2.setBounds(430,240,300,170);

        centro.add(card2);

        JPanel card3 =
                crearCard(

                        "Ventas",

                        "Registra operaciones comerciales"

                );

        card3.setBounds(790,240,300,170);

        centro.add(card3);

        JPanel card4 =
                crearCard(

                        "Dashboard",

                        "Analiza actividad empresarial"

                );

        card4.setBounds(250,470,300,170);

        centro.add(card4);

        JPanel card5 =
                crearCard(

                        "Historial",

                        "Consulta ventas registradas"

                );

        card5.setBounds(610,470,300,170);

        centro.add(card5);

        add(centro,BorderLayout.CENTER);



        btnDashboard.addActionListener(
                e -> new DashboardWindow()
        );

        btnProductos.addActionListener(
                e -> new ProductWindow()
        );

        btnClientes.addActionListener(
                e -> new ClientWindow()
        );

        btnVentas.addActionListener(
                e -> new SalesWindow()
        );

        btnHistorial.addActionListener(
                e -> new VentasHistorialWindow()
        );

        btnSalir.addActionListener(
                e -> {

                    dispose();

                    new LoginWindow();

                }
        );

        setVisible(true);

    }



    private JButton crearBoton(String texto){

        JButton boton =
                new JButton(texto);

        boton.setFocusPainted(false);

        boton.setBackground(
                new Color(35,35,35)
        );

        boton.setForeground(
                Color.WHITE
        );

        boton.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        16
                )
        );

        boton.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        boton.setBorder(
                BorderFactory.createEmptyBorder(
                        12,
                        20,
                        12,
                        20
                )
        );

        return boton;

    }



    private JPanel crearCard(

            String titulo,

            String descripcion

    ){

        JPanel card =
                new JPanel();

        card.setLayout(null);

        card.setBackground(
                new Color(40,40,40)
        );

        card.setBorder(
                BorderFactory.createLineBorder(
                        new Color(65,65,65),
                        2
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
                        24
                )
        );

        lblTitulo.setBounds(25,30,250,35);

        card.add(lblTitulo);

        JLabel lblDescripcion =
                new JLabel(descripcion);

        lblDescripcion.setForeground(
                Color.LIGHT_GRAY
        );

        lblDescripcion.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        16
                )
        );

        lblDescripcion.setBounds(25,90,240,30);

        card.add(lblDescripcion);

        return card;

    }

}