package ui;

import dao.FacturaDAO;
import model.Factura;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Date;

public class FacturaCRUD extends JFrame {

    private JTable tabla;
    private JTextField txtId, txtFecha, txtIdCliente, txtIdVendedor;
    private FacturaDAO facturaDAO;

    public FacturaCRUD() {
        facturaDAO = new FacturaDAO();

        setTitle("Gestión de Facturas");
        setSize(650, 400);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new GridLayout(5, 2));

        txtId = new JTextField();
        txtId.setEnabled(false);
        txtFecha = new JTextField();
        txtIdCliente = new JTextField();
        txtIdVendedor = new JTextField();

        formPanel.add(new JLabel("ID Factura:"));
        formPanel.add(txtId);
        formPanel.add(new JLabel("Fecha (yyyy-mm-dd):"));
        formPanel.add(txtFecha);
        formPanel.add(new JLabel("ID Cliente:"));
        formPanel.add(txtIdCliente);
        formPanel.add(new JLabel("ID Vendedor:"));
        formPanel.add(txtIdVendedor);

        JButton btnAgregar = new JButton("Agregar");
        btnAgregar.addActionListener(this::agregarFactura);
        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.addActionListener(this::eliminarFactura);
        formPanel.add(btnAgregar);
        formPanel.add(btnEliminar);

        add(formPanel, BorderLayout.NORTH);

        tabla = new JTable();
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        cargarFacturas();

        tabla.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int fila = tabla.getSelectedRow();
                if (fila >= 0) {
                    txtId.setText(tabla.getValueAt(fila, 0).toString());
                    txtFecha.setText(tabla.getValueAt(fila, 1).toString());
                    txtIdCliente.setText(tabla.getValueAt(fila, 2).toString());
                    txtIdVendedor.setText(tabla.getValueAt(fila, 3).toString());
                }
            }
        });
    }

    private void cargarFacturas() {
        DefaultTableModel model = new DefaultTableModel(
                new Object[]{"ID", "Fecha", "ID Cliente", "ID Vendedor"}, 0);
        for (Factura f : facturaDAO.listarFacturas()) {
            model.addRow(new Object[]{f.getIdFactura(), f.getFecha(), f.getIdCliente(), f.getIdVendedor()});
        }
        tabla.setModel(model);
    }

    private void agregarFactura(ActionEvent e) {
        try {
            Date fecha = java.sql.Date.valueOf(txtFecha.getText());
            int idCliente = Integer.parseInt(txtIdCliente.getText());
            int idVendedor = Integer.parseInt(txtIdVendedor.getText());

            Factura f = new Factura(fecha, idCliente, idVendedor);
            if (facturaDAO.agregarFactura(f)) {
                JOptionPane.showMessageDialog(this, "Factura agregada");
                cargarFacturas();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al agregar factura: " + ex.getMessage());
        }
    }

    private void eliminarFactura(ActionEvent e) {
        int fila = tabla.getSelectedRow();
        if (fila >= 0) {
            int id = (int) tabla.getValueAt(fila, 0);
            if (facturaDAO.eliminarFactura(id)) {
                JOptionPane.showMessageDialog(this, "Factura eliminada");
                cargarFacturas();
            }
        } else {
            JOptionPane.showMessageDialog(this, "Selecciona una factura para eliminar");
        }
    }
}





