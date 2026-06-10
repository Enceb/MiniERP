package com.sneakerstock.view;

import com.sneakerstock.dao.ClienteDAO;
import com.sneakerstock.model.Cliente;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;

public class ClientWindow extends JFrame {

    private JTable tablaClientes;

    private DefaultTableModel modeloTabla;

    private ClienteDAO clienteDAO;

    public ClientWindow(){

        clienteDAO = new ClienteDAO();

        setTitle("Clientes");

        setSize(1100,700);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        getContentPane().setBackground(
                new Color(28,28,28)
        );



        JPanel topPanel = new JPanel();

        topPanel.setBackground(new Color(20,20,20));

        topPanel.setLayout(new BorderLayout());

        topPanel.setBorder(
                new EmptyBorder(20,25,20,25)
        );

        JLabel titulo =
                new JLabel("👥 Gestión de Clientes");

        titulo.setForeground(Color.WHITE);

        titulo.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        30
                )
        );

        topPanel.add(titulo,BorderLayout.WEST);

        add(topPanel,BorderLayout.NORTH);



        modeloTabla = new DefaultTableModel();

        modeloTabla.addColumn("ID");

        modeloTabla.addColumn("Nombre");

        modeloTabla.addColumn("Teléfono");

        modeloTabla.addColumn("Correo");

        modeloTabla.addColumn("Puntos");

        modeloTabla.addColumn("Gastado");

        tablaClientes = new JTable(modeloTabla);

        tablaClientes.setBackground(
                new Color(40,40,40)
        );

        tablaClientes.setForeground(Color.WHITE);

        tablaClientes.setGridColor(
                new Color(60,60,60)
        );

        tablaClientes.setRowHeight(35);

        tablaClientes.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        16
                )
        );

        tablaClientes.setSelectionBackground(
                new Color(0,180,120)
        );

        tablaClientes.setSelectionForeground(
                Color.WHITE
        );

        JTableHeader header =
                tablaClientes.getTableHeader();

        header.setBackground(
                new Color(18,18,18)
        );

        header.setForeground(Color.WHITE);

        header.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        16
                )
        );

        DefaultTableCellRenderer center =
                new DefaultTableCellRenderer();

        center.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        for(int i = 0;
            i < tablaClientes.getColumnCount();
            i++){

            tablaClientes.getColumnModel()
                    .getColumn(i)
                    .setCellRenderer(center);

        }

        JScrollPane scroll =
                new JScrollPane(tablaClientes);

        scroll.getViewport().setBackground(
                new Color(40,40,40)
        );

        scroll.setBorder(
                BorderFactory.createEmptyBorder()
        );

        add(scroll,BorderLayout.CENTER);



        JPanel panelBotones =
                new JPanel();

        panelBotones.setBackground(
                new Color(28,28,28)
        );

        panelBotones.setBorder(
                new EmptyBorder(15,15,15,15)
        );

        JButton btnAgregar =
                crearBoton("➕ Agregar");

        JButton btnActualizar =
                crearBoton("Actualizar");

        JButton btnEliminar =
                crearBoton("🗑 Eliminar");

        panelBotones.add(btnAgregar);

        panelBotones.add(btnActualizar);

        panelBotones.add(btnEliminar);

        add(panelBotones,BorderLayout.SOUTH);



        btnActualizar.addActionListener(
                e -> cargarClientes()
        );

        btnAgregar.addActionListener(
                e -> agregarCliente()
        );

        btnEliminar.addActionListener(
                e -> eliminarCliente()
        );

        cargarClientes();

        setVisible(true);

    }



    private void cargarClientes(){

        modeloTabla.setRowCount(0);

        List<Cliente> clientes =
                clienteDAO.obtenerClientes();

        for(Cliente c : clientes){

            Object fila[] = {

                    c.getId(),

                    c.getNombre(),

                    c.getTelefono(),

                    c.getCorreo(),

                    c.getPuntos(),

                    c.getGastadoTotal()

            };

            modeloTabla.addRow(fila);

        }

    }



    private void agregarCliente(){

        JTextField nombre =
                new JTextField();

        JTextField telefono =
                new JTextField();

        JTextField correo =
                new JTextField();

        Object[] mensaje = {

                "Nombre",nombre,

                "Teléfono",telefono,

                "Correo",correo

        };

        int opcion =
                JOptionPane.showConfirmDialog(

                        this,

                        mensaje,

                        "Nuevo Cliente",

                        JOptionPane.OK_CANCEL_OPTION

                );

        if(opcion == JOptionPane.OK_OPTION){

            Cliente cliente =
                    new Cliente();

            cliente.setNombre(
                    nombre.getText()
            );

            cliente.setTelefono(
                    telefono.getText()
            );

            cliente.setCorreo(
                    correo.getText()
            );

            clienteDAO.insertarCliente(cliente);

            cargarClientes();

        }

    }



    private void eliminarCliente(){

        int fila =
                tablaClientes.getSelectedRow();

        if(fila == -1){

            JOptionPane.showMessageDialog(

                    this,

                    "Selecciona un cliente"

            );

            return;

        }

        int id =
                (int) modeloTabla.getValueAt(
                        fila,
                        0
                );

        clienteDAO.eliminarCliente(id);

        cargarClientes();

    }



    private JButton crearBoton(String texto){

        JButton boton =
                new JButton(texto);

        boton.setFocusPainted(false);

        boton.setBackground(
                new Color(45,45,45)
        );

        boton.setForeground(Color.WHITE);

        boton.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        15
                )
        );

        boton.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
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

}