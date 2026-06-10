package com.sneakerstock.view;

import com.sneakerstock.dao.VentaDAO;
import com.sneakerstock.model.Venta;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;

public class VentasHistorialWindow extends JFrame {

    private JTable tabla;

    private DefaultTableModel modelo;

    private VentaDAO ventaDAO;

    public VentasHistorialWindow(){

        ventaDAO = new VentaDAO();

        setTitle("Historial de Ventas");

        setSize(1200,750);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        getContentPane().setBackground(
                new Color(24,24,24)
        );



        JPanel topPanel =
                new JPanel();

        topPanel.setLayout(
                new BorderLayout()
        );

        topPanel.setBackground(
                new Color(18,18,18)
        );

        topPanel.setBorder(
                new EmptyBorder(
                        20,
                        25,
                        20,
                        25
                )
        );

        JLabel titulo =
                new JLabel(
                        "🧾 Historial de Ventas"
                );

        titulo.setForeground(
                Color.WHITE
        );

        titulo.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        30
                )
        );

        topPanel.add(
                titulo,
                BorderLayout.WEST
        );

        JLabel info =
                new JLabel(
                        "Registro completo de operaciones"
                );

        info.setForeground(
                Color.LIGHT_GRAY
        );

        info.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        15
                )
        );

        topPanel.add(
                info,
                BorderLayout.EAST
        );

        add(
                topPanel,
                BorderLayout.NORTH
        );


        modelo =
                new DefaultTableModel();

        modelo.addColumn("ID");

        modelo.addColumn("Cliente");

        modelo.addColumn("Producto");

        modelo.addColumn("Cantidad");

        modelo.addColumn("Total (€)");

        tabla =
                new JTable(modelo){

                    @Override
                    public Component prepareRenderer(

                            javax.swing.table.TableCellRenderer renderer,

                            int row,

                            int column

                    ){

                        Component c =
                                super.prepareRenderer(
                                        renderer,
                                        row,
                                        column
                                );

                        if(isRowSelected(row)){

                            c.setBackground(
                                    new Color(
                                            0,
                                            180,
                                            120
                                    )
                            );

                            c.setForeground(
                                    Color.WHITE
                            );

                        }

                        else{

                            c.setBackground(
                                    new Color(
                                            40,
                                            40,
                                            40
                                    )
                            );

                            c.setForeground(
                                    Color.WHITE
                            );

                        }

                        return c;

                    }

                };

        tabla.setRowHeight(38);

        tabla.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        16
                )
        );

        tabla.setGridColor(
                new Color(60,60,60)
        );

        tabla.setSelectionBackground(
                new Color(0,180,120)
        );

        tabla.setSelectionForeground(
                Color.WHITE
        );

        JTableHeader header =
                tabla.getTableHeader();

        header.setBackground(
                new Color(18,18,18)
        );

        header.setForeground(
                Color.WHITE
        );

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

        for(
                int i = 0;
                i < tabla.getColumnCount();
                i++
        ){

            tabla.getColumnModel()
                    .getColumn(i)
                    .setCellRenderer(center);

        }

        JScrollPane scroll =
                new JScrollPane(tabla);

        scroll.getViewport().setBackground(
                new Color(40,40,40)
        );

        scroll.setBorder(
                BorderFactory.createEmptyBorder()
        );

        add(
                scroll,
                BorderLayout.CENTER
        );



        JPanel bottomPanel =
                new JPanel();

        bottomPanel.setBackground(
                new Color(24,24,24)
        );

        bottomPanel.setBorder(
                new EmptyBorder(
                        15,
                        15,
                        15,
                        15
                )
        );

        JButton btnActualizar =
                crearBoton(
                        "Actualizar"
                );

        JButton btnNuevaVenta =
                crearBoton(
                        "Nueva Venta"
                );

        bottomPanel.add(btnActualizar);

        bottomPanel.add(btnNuevaVenta);

        add(
                bottomPanel,
                BorderLayout.SOUTH
        );



        btnActualizar.addActionListener(
                e -> cargarVentas()
        );

        btnNuevaVenta.addActionListener(
                e -> new SalesWindow()
        );

        cargarVentas();

        setVisible(true);

    }



    private void cargarVentas(){

        modelo.setRowCount(0);

        List<Venta> ventas =
                ventaDAO.obtenerVentas();

        for(Venta v : ventas){

            Object[] fila = {

                    v.getId(),

                    v.getClienteId(),

                    v.getProductoId(),

                    v.getCantidad(),

                    v.getTotal()

            };

            modelo.addRow(fila);

        }

    }



    private JButton crearBoton(
            String texto
    ){

        JButton boton =
                new JButton(texto);

        boton.setFocusPainted(false);

        boton.setBackground(
                new Color(40,40,40)
        );

        boton.setForeground(
                Color.WHITE
        );

        boton.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        15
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
                        22,
                        12,
                        22
                )
        );

        return boton;

    }

}