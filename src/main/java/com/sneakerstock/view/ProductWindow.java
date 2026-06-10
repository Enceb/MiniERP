package com.sneakerstock.view;

import com.sneakerstock.dao.ProductoDAO;
import com.sneakerstock.model.Producto;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.util.List;

public class ProductWindow extends JFrame {

    private JTable tablaProductos;

    private DefaultTableModel modeloTabla;

    private ProductoDAO productoDAO;

    private JTextField txtBuscar;

    private TableRowSorter<DefaultTableModel> sorter;

    public ProductWindow() {

        productoDAO = new ProductoDAO();

        setTitle("Productos");

        setSize(1200,750);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        getContentPane().setBackground(
                new Color(28,28,28)
        );



        JPanel topPanel =
                new JPanel(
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
                        "Gestión de Productos"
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

        txtBuscar =
                new JTextField();

        txtBuscar.setPreferredSize(
                new Dimension(250,40)
        );

        txtBuscar.setBackground(
                new Color(40,40,40)
        );

        txtBuscar.setForeground(
                Color.WHITE
        );

        txtBuscar.setCaretColor(
                Color.WHITE
        );

        txtBuscar.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        15
                )
        );

        txtBuscar.setBorder(
                BorderFactory.createCompoundBorder(

                        BorderFactory.createLineBorder(
                                new Color(70,70,70)
                        ),

                        new EmptyBorder(
                                5,
                                10,
                                5,
                                10
                        )

                )
        );

        JPanel searchPanel =
                new JPanel();

        searchPanel.setBackground(
                new Color(18,18,18)
        );

        JLabel lupa =
                new JLabel("🔍");

        lupa.setForeground(Color.WHITE);

        searchPanel.add(lupa);

        searchPanel.add(txtBuscar);

        topPanel.add(
                searchPanel,
                BorderLayout.EAST
        );

        add(
                topPanel,
                BorderLayout.NORTH
        );



        modeloTabla =
                new DefaultTableModel();

        modeloTabla.addColumn("ID");

        modeloTabla.addColumn("Nombre");

        modeloTabla.addColumn("Categoría");

        modeloTabla.addColumn("Precio");

        modeloTabla.addColumn("Stock");

        tablaProductos =
                new JTable(modeloTabla){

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

                        int stock =
                                Integer.parseInt(
                                        getValueAt(
                                                row,
                                                4
                                        ).toString()
                                );

                        if(isRowSelected(row)){

                            c.setBackground(
                                    new Color(
                                            0,
                                            180,
                                            120
                                    )
                            );

                        }

                        else if(stock <= 5){

                            c.setBackground(
                                    new Color(
                                            120,
                                            30,
                                            30
                                    )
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

                        }

                        c.setForeground(Color.WHITE);

                        return c;

                    }

                };

        sorter =
                new TableRowSorter<>(modeloTabla);

        tablaProductos.setRowSorter(sorter);

        txtBuscar.addKeyListener(
                new java.awt.event.KeyAdapter(){

                    public void keyReleased(
                            java.awt.event.KeyEvent e
                    ){

                        String texto =
                                txtBuscar.getText();

                        sorter.setRowFilter(

                                RowFilter.regexFilter(
                                        "(?i)" + texto
                                )

                        );

                    }

                }
        );

        tablaProductos.setRowHeight(38);

        tablaProductos.setBackground(
                new Color(40,40,40)
        );

        tablaProductos.setForeground(
                Color.WHITE
        );

        tablaProductos.setGridColor(
                new Color(60,60,60)
        );

        tablaProductos.setSelectionBackground(
                new Color(0,180,120)
        );

        tablaProductos.setSelectionForeground(
                Color.WHITE
        );

        JTableHeader header =
                tablaProductos.getTableHeader();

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
                i < tablaProductos.getColumnCount();
                i++
        ){

            tablaProductos.getColumnModel()
                    .getColumn(i)
                    .setCellRenderer(center);

        }

        JScrollPane scroll =
                new JScrollPane(tablaProductos);

        scroll.getViewport().setBackground(
                new Color(40,40,40)
        );

        scroll.setBackground(
                new Color(40,40,40)
        );

        scroll.setBorder(
                BorderFactory.createEmptyBorder()
        );

        add(
                scroll,
                BorderLayout.CENTER
        );



        JPanel bottom =
                new JPanel();

        bottom.setBackground(
                new Color(24,24,24)
        );

        JButton btnActualizar =
                crearBoton("🔄 Actualizar");

        JButton btnAgregar =
                crearBoton("➕ Agregar");

        JButton btnEditar =
                crearBoton("✏ Editar");

        JButton btnEliminar =
                crearBoton("🗑 Eliminar");

        bottom.add(btnActualizar);

        bottom.add(btnAgregar);

        bottom.add(btnEditar);

        bottom.add(btnEliminar);

        add(
                bottom,
                BorderLayout.SOUTH
        );


        btnActualizar.addActionListener(
                e -> cargarProductos()
        );

        btnAgregar.addActionListener(
                e -> agregarProducto()
        );

        btnEditar.addActionListener(
                e -> editarProducto()
        );

        btnEliminar.addActionListener(
                e -> eliminarProducto()
        );

        cargarProductos();

        setVisible(true);

    }



    private void cargarProductos(){

        modeloTabla.setRowCount(0);

        List<Producto> productos =
                productoDAO.obtenerProductos();

        for(Producto p : productos){

            Object[] fila = {

                    p.getId(),

                    p.getNombre(),

                    p.getCategoria(),

                    p.getPrecio(),

                    p.getStock()

            };

            modeloTabla.addRow(fila);

        }

    }


    private void agregarProducto(){

        JTextField nombre =
                new JTextField();

        JTextField categoria =
                new JTextField();

        JTextField precio =
                new JTextField();

        JTextField stock =
                new JTextField();

        Object[] mensaje = {

                "Nombre",nombre,

                "Categoría",categoria,

                "Precio",precio,

                "Stock",stock

        };

        int opcion =
                JOptionPane.showConfirmDialog(

                        this,

                        mensaje,

                        "Nuevo Producto",

                        JOptionPane.OK_CANCEL_OPTION

                );

        if(opcion == JOptionPane.OK_OPTION){

            Producto producto =
                    new Producto(

                            nombre.getText(),

                            categoria.getText(),

                            Double.parseDouble(
                                    precio.getText()
                            ),

                            Integer.parseInt(
                                    stock.getText()
                            )

                    );

            productoDAO.insertarProducto(producto);

            cargarProductos();

        }

    }



    private void editarProducto(){

        int fila =
                tablaProductos.getSelectedRow();

        if(fila == -1){

            JOptionPane.showMessageDialog(

                    this,

                    "Selecciona un producto"

            );

            return;

        }

        int id =
                (int) modeloTabla.getValueAt(
                        fila,
                        0
                );

        JTextField nombre =
                new JTextField(
                        modeloTabla.getValueAt(
                                fila,
                                1
                        ).toString()
                );

        JTextField categoria =
                new JTextField(
                        modeloTabla.getValueAt(
                                fila,
                                2
                        ).toString()
                );

        JTextField precio =
                new JTextField(
                        modeloTabla.getValueAt(
                                fila,
                                3
                        ).toString()
                );

        JTextField stock =
                new JTextField(
                        modeloTabla.getValueAt(
                                fila,
                                4
                        ).toString()
                );

        Object[] mensaje = {

                "Nombre",nombre,

                "Categoría",categoria,

                "Precio",precio,

                "Stock",stock

        };

        int opcion =
                JOptionPane.showConfirmDialog(

                        this,

                        mensaje,

                        "Editar Producto",

                        JOptionPane.OK_CANCEL_OPTION

                );

        if(opcion == JOptionPane.OK_OPTION){

            Producto producto =
                    new Producto(

                            nombre.getText(),

                            categoria.getText(),

                            Double.parseDouble(
                                    precio.getText()
                            ),

                            Integer.parseInt(
                                    stock.getText()
                            )

                    );

            producto.setId(id);

            productoDAO.actualizarProducto(producto);

            cargarProductos();

        }

    }



    private void eliminarProducto(){

        int fila =
                tablaProductos.getSelectedRow();

        if(fila == -1){

            JOptionPane.showMessageDialog(

                    this,

                    "Selecciona un producto"

            );

            return;

        }

        int id =
                (int) modeloTabla.getValueAt(
                        fila,
                        0
                );

        productoDAO.eliminarProducto(id);

        cargarProductos();

    }



    private JButton crearBoton(String texto){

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