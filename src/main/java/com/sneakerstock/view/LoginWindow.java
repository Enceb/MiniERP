package com.sneakerstock.view;

import com.sneakerstock.dao.UsuarioDAO;
import com.sneakerstock.model.Usuario;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginWindow extends JFrame {

    private JTextField txtUsuario;

    private JPasswordField txtPassword;

    private JLabel lblEstado;

    private UsuarioDAO usuarioDAO;

    public LoginWindow(){

        usuarioDAO = new UsuarioDAO();

        setTitle("MiniERP Login");

        setSize(600,500);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setResizable(false);

        JPanel fondo =
                new JPanel();

        fondo.setBackground(
                new Color(20,20,20)
        );

        fondo.setLayout(null);



        JLabel logo =
                new JLabel("MiniERP");

        logo.setForeground(
                new Color(0,220,150)
        );

        logo.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        46
                )
        );

        logo.setBounds(180,50,300,50);

        fondo.add(logo);

        JLabel subtitulo =
                new JLabel(
                        "Business Management System"
                );

        subtitulo.setForeground(
                Color.LIGHT_GRAY
        );

        subtitulo.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        18
                )
        );

        subtitulo.setBounds(155,105,320,30);

        fondo.add(subtitulo);



        JPanel card =
                new JPanel();

        card.setLayout(null);

        card.setBackground(
                new Color(35,35,35)
        );

        card.setBounds(90,170,400,220);

        card.setBorder(
                BorderFactory.createLineBorder(
                        new Color(60,60,60),
                        2
                )
        );



        JLabel lblUsuario =
                new JLabel("Usuario");

        lblUsuario.setForeground(
                Color.WHITE
        );

        lblUsuario.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        16
                )
        );

        lblUsuario.setBounds(35,25,120,25);

        card.add(lblUsuario);

        txtUsuario =
                new JTextField();

        txtUsuario.setBounds(35,55,320,42);

        estilizarInput(txtUsuario);

        card.add(txtUsuario);



        JLabel lblPassword =
                new JLabel("Contraseña");

        lblPassword.setForeground(
                Color.WHITE
        );

        lblPassword.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        16
                )
        );

        lblPassword.setBounds(35,115,140,25);

        card.add(lblPassword);

        txtPassword =
                new JPasswordField();

        txtPassword.setBounds(35,145,320,42);

        estilizarInput(txtPassword);

        card.add(txtPassword);

        fondo.add(card);



        lblEstado =
                new JLabel("");

        lblEstado.setForeground(
                new Color(255,120,120)
        );

        lblEstado.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        14
                )
        );

        lblEstado.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        lblEstado.setBounds(100,400,380,25);

        fondo.add(lblEstado);



        JButton btnLogin =
                new JButton("INICIAR SESIÓN");

        btnLogin.setBounds(190,435,200,45);

        btnLogin.setFocusPainted(false);

        btnLogin.setBackground(
                new Color(0,200,140)
        );

        btnLogin.setForeground(
                Color.WHITE
        );

        btnLogin.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        16
                )
        );

        btnLogin.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        btnLogin.addActionListener(
                e -> hacerLogin()
        );

        fondo.add(btnLogin);

        add(fondo);

        setVisible(true);

    }



    private void hacerLogin(){

        String username =
                txtUsuario.getText();

        String password =
                String.valueOf(
                        txtPassword.getPassword()
                );

        Usuario usuario =
                usuarioDAO.login(
                        username,
                        password
                );

        if(usuario != null){

            new MainWindow(usuario);

            dispose();

        }

        else{

            lblEstado.setText(
                    "Credenciales incorrectas"
            );

        }

    }


    private void estilizarInput(
            JTextField campo
    ){

        campo.setBackground(
                new Color(50,50,50)
        );

        campo.setForeground(
                Color.WHITE
        );

        campo.setCaretColor(
                Color.WHITE
        );

        campo.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        16
                )
        );

        campo.setBorder(
                new EmptyBorder(
                        5,
                        12,
                        5,
                        12
                )
        );

    }

}