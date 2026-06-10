package com.sneakerstock.view;

import com.sneakerstock.dao.ClienteDAO;
import com.sneakerstock.dao.ProductoDAO;
import com.sneakerstock.dao.VentaDAO;
import com.sneakerstock.model.Cliente;
import com.sneakerstock.model.Producto;
import com.sneakerstock.model.Venta;
import com.sneakerstock.utils.TicketGenerator;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class SalesWindow extends JFrame {

    private JComboBox<String> comboClientes;

    private JComboBox<String> comboProductos;

    private JTextField txtCantidad;

    private ClienteDAO clienteDAO;

    private ProductoDAO productoDAO;

    private VentaDAO ventaDAO;

    private List<Cliente> clientes;

    private List<Producto> productos;

    public SalesWindow(){

        clienteDAO = new ClienteDAO();

        productoDAO = new ProductoDAO();

        ventaDAO = new VentaDAO();

        clientes = clienteDAO.obtenerClientes();

        productos = productoDAO.obtenerProductos();

        setTitle("Nueva Venta");

        setSize(700,550);

        setLocationRelativeTo(null);

        setLayout(null);

        getContentPane().setBackground(
                new Color(28,28,28)
        );

        JLabel titulo =
                new JLabel("Registrar Venta");

        titulo.setForeground(Color.WHITE);

        titulo.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        34
                )
        );

        titulo.setBounds(180,40,400,50);

        add(titulo);

        JPanel card = new JPanel();

        card.setLayout(null);

        card.setBackground(new Color(40,40,40));

        card.setBounds(90,120,500,300);

        card.setBorder(
                BorderFactory.createLineBorder(
                        new Color(70,70,70),
                        2
                )
        );

        JLabel lblCliente =
                crearLabel("Cliente");

        lblCliente.setBounds(40,30,120,25);

        card.add(lblCliente);

        comboClientes =
                new JComboBox<>();

        comboClientes.setBounds(40,60,400,40);

        estilizarCombo(comboClientes);

        for(Cliente c : clientes){

            comboClientes.addItem(
                    c.getNombre()
            );

        }

        card.add(comboClientes);

        JLabel lblProducto =
                crearLabel("Producto");

        lblProducto.setBounds(40,120,120,25);

        card.add(lblProducto);

        comboProductos =
                new JComboBox<>();

        comboProductos.setBounds(40,150,400,40);

        estilizarCombo(comboProductos);

        for(Producto p : productos){

            comboProductos.addItem(
                    p.getNombre()
            );

        }

        card.add(comboProductos);

        JLabel lblCantidad =
                crearLabel("Cantidad");

        lblCantidad.setBounds(40,210,120,25);

        card.add(lblCantidad);

        txtCantidad =
                new JTextField();

        txtCantidad.setBounds(40,240,400,40);

        txtCantidad.setBackground(
                new Color(55,55,55)
        );

        txtCantidad.setForeground(Color.WHITE);

        txtCantidad.setCaretColor(Color.WHITE);

        txtCantidad.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        16
                )
        );

        txtCantidad.setBorder(
                new EmptyBorder(5,10,5,10)
        );

        card.add(txtCantidad);

        add(card);

        JButton btnRegistrar =
                new JButton("REGISTRAR VENTA");

        btnRegistrar.setBounds(220,450,240,45);

        btnRegistrar.setFocusPainted(false);

        btnRegistrar.setBackground(
                new Color(0,200,140)
        );

        btnRegistrar.setForeground(Color.WHITE);

        btnRegistrar.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        16
                )
        );

        btnRegistrar.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        btnRegistrar.addActionListener(
                e -> registrarVenta()
        );

        add(btnRegistrar);

        setVisible(true);

    }

    private void registrarVenta(){

        try{

            Cliente cliente =
                    clientes.get(
                            comboClientes.getSelectedIndex()
                    );

            Producto producto =
                    productos.get(
                            comboProductos.getSelectedIndex()
                    );

            int cantidad =
                    Integer.parseInt(
                            txtCantidad.getText()
                    );

            double total =
                    producto.getPrecio() * cantidad;

            Venta venta =
                    new Venta(

                            cliente.getId(),

                            producto.getId(),

                            cantidad,

                            total

                    );

            boolean ok =
                    ventaDAO.registrarVenta(venta);

            if(ok){

                int nuevoStock =
                        producto.getStock() - cantidad;

                producto.setStock(nuevoStock);

                productoDAO.actualizarProducto(producto);


                TicketGenerator.generarTicket(

                        cliente.getNombre(),

                        producto.getNombre(),

                        cantidad,

                        total

                );

                JOptionPane.showMessageDialog(

                        this,

                        "Venta registrada y ticket generado"

                );

                dispose();

            }

            else{

                JOptionPane.showMessageDialog(

                        this,

                        "Error al registrar venta"

                );

            }

        }

        catch(Exception e){

            JOptionPane.showMessageDialog(

                    this,

                    "Datos inválidos"

            );

        }

    }

    private JLabel crearLabel(String texto){

        JLabel label =
                new JLabel(texto);

        label.setForeground(Color.WHITE);

        label.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        16
                )
        );

        return label;

    }

    private void estilizarCombo(
            JComboBox<String> combo
    ){

        combo.setBackground(
                new Color(55,55,55)
        );

        combo.setForeground(Color.WHITE);

        combo.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        15
                )
        );

    }

}