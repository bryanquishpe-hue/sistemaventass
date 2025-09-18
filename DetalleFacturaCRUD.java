package ui;

import dao.DetalleFacturaDAO;
import dao.ProductoDAO;
import model.DetalleFactura;
import model.Producto;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class DetalleFacturaCRUD extends JFrame {

    private JTable tabla;
    private JTextField txtIdDetalle, txtIdFactura, txtIdProducto, txtCantidad, txtSubtotal;
    private DetalleFacturaDAO detalleDAO;
    private ProductoDAO productoDAO;

    public DetalleFacturaCRUD() {
        detalleDAO = new DetalleFacturaDAO();
        productoDAO = new ProductoDAO();

        setTitle("Detalle de Factura");
        setSize(700, 400);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new GridLayout(6, 2));

        txtIdDetalle = new JTextField(); txtIdDetalle.setEnabled(false);
        txtIdFactura = new JTextField();
        txtIdProducto = new JTextField();
        txtCantidad = new JTextField();
        txtSubtotal = new JTextField(); txtSubtotal.setEnabled(false);

        formPanel.add(new JLabel("ID Detalle:")); formPanel.add(txtIdDetalle);
        formPanel.add(new JLabel("ID Factura:")); formPanel.add(txtIdFactura);
        formPanel.add(new JLabel("ID Producto:")); formPanel.add(txtIdProducto);
        formPanel.add(new JLabel("Cantidad:")); formPanel.add(txtCantidad);
        formPanel.add(new JLabel("Subtotal:")); formPanel.add(txtSubtotal);

        JButton btnAgregar = new JButton("Agregar");
        btnAgregar.addActionListener(this::agregarDetalle);
        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.addActionListener(this::eliminarDetalle);
        formPanel.add(btnAgregar); formPanel.add(btnEliminar);

        add(formPanel, BorderLayout.NORTH);

        tabla = new JTable();
        add(new JScrollPane(tabla), BorderLayout.CENTER);
    }

    private void cargarDetalles(int idFactura) {
        DefaultTableModel model = new DefaultTableModel(new Object[]{"ID Detalle", "ID Factura", "ID Producto", "Cantidad", "Subtotal"}, 0);
        List<DetalleFactura> detalles = detalleDAO.listarDetalles(idFactura);
        for (DetalleFactura d : detalles) {
            model.addRow(new Object[]{d.getIdDetalle(), d.getIdFactura(), d.getIdProducto(), d.getCantidad(), d.getSubtotal()});
        }
        tabla.setModel(model);
    }

    private void agregarDetalle(ActionEvent e) {
        try {
            int idFactura = Integer.parseInt(txtIdFactura.getText());
            int idProducto = Integer.parseInt(txtIdProducto.getText());
            int cantidad = Integer.parseInt(txtCantidad.getText());

            Producto p = productoDAO.buscarProductoPorId(idProducto);
            if (p == null) {
                JOptionPane.showMessageDialog(this, "Producto no encontrado");
                return;
            }

            DetalleFactura d = new DetalleFactura(idFactura, idProducto, cantidad, p.getPrecio());
            if (detalleDAO.agregarDetalle(d)) {
                JOptionPane.showMessageDialog(this, "Detalle agregado");
                txtSubtotal.setText(String.valueOf(d.getSubtotal()));
                cargarDetalles(idFactura);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void eliminarDetalle(ActionEvent e) {
        int fila = tabla.getSelectedRow();
        if (fila >= 0) {
            int idDetalle = (int) tabla.getValueAt(fila, 0);
            if (detalleDAO.eliminarDetalle(idDetalle)) {
                JOptionPane.showMessageDialog(this, "Detalle eliminado");
                int idFactura = Integer.parseInt(txtIdFactura.getText());
                cargarDetalles(idFactura);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Selecciona un detalle para eliminar");
        }
    }
}
