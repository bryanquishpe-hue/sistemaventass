package ui;

import dao.ProductoDAO;
import model.Producto;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;

public class ProductoCRUD extends JFrame {

    private JTable tabla;
    private JTextField txtId, txtNombre, txtPrecio, txtStock;
    private ProductoDAO productoDAO;

    public ProductoCRUD() {
        productoDAO = new ProductoDAO();

        setTitle("Gestión de Productos");
        setSize(600, 400);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new GridLayout(5, 2));

        txtId = new JTextField();
        txtId.setEnabled(false);
        txtNombre = new JTextField();
        txtPrecio = new JTextField();
        txtStock = new JTextField();

        formPanel.add(new JLabel("ID Producto:"));
        formPanel.add(txtId);
        formPanel.add(new JLabel("Nombre:"));
        formPanel.add(txtNombre);
        formPanel.add(new JLabel("Precio:"));
        formPanel.add(txtPrecio);
        formPanel.add(new JLabel("Stock:"));
        formPanel.add(txtStock);

        JButton btnAgregar = new JButton("Agregar");
        btnAgregar.addActionListener(this::agregarProducto);
        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.addActionListener(this::eliminarProducto);
        formPanel.add(btnAgregar);
        formPanel.add(btnEliminar);

        add(formPanel, BorderLayout.NORTH);

        tabla = new JTable();
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        cargarProductos();

        tabla.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int fila = tabla.getSelectedRow();
                if (fila >= 0) {
                    txtId.setText(tabla.getValueAt(fila, 0).toString());
                    txtNombre.setText(tabla.getValueAt(fila, 1).toString());
                    txtPrecio.setText(tabla.getValueAt(fila, 2).toString());
                    txtStock.setText(tabla.getValueAt(fila, 3).toString());
                }
            }
        });
    }

    private void cargarProductos() {
        DefaultTableModel model = new DefaultTableModel(new Object[]{"ID", "Nombre", "Precio", "Stock"}, 0);
        for (Producto p : productoDAO.listarProductos()) {
            model.addRow(new Object[]{p.getIdProducto(), p.getNombre(), p.getPrecio(), p.getStock()});
        }
        tabla.setModel(model);
    }

    private void agregarProducto(ActionEvent e) {
        try {
            String nombre = txtNombre.getText();
            double precio = Double.parseDouble(txtPrecio.getText());
            int stock = Integer.parseInt(txtStock.getText());

            Producto p = new Producto(nombre, precio, stock);
            if (productoDAO.agregarProducto(p)) {
                JOptionPane.showMessageDialog(this, "Producto agregado");
                cargarProductos();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al agregar producto: " + ex.getMessage());
        }
    }

    private void eliminarProducto(ActionEvent e) {
        int fila = tabla.getSelectedRow();
        if (fila >= 0) {
            int id = (int) tabla.getValueAt(fila, 0);
            if (productoDAO.eliminarProducto(id)) {
                JOptionPane.showMessageDialog(this, "Producto eliminado");
                cargarProductos();
            }
        } else {
            JOptionPane.showMessageDialog(this, "Selecciona un producto para eliminar");
        }
    }
}



