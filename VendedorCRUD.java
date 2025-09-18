package ui;

import dao.VendedorDAO;
import model.Vendedor;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;

public class VendedorCRUD extends JFrame {

    private JTable tabla;
    private JTextField txtId, txtNombre, txtUsuario, txtPassword;
    private VendedorDAO vendedorDAO;

    public VendedorCRUD() {
        vendedorDAO = new VendedorDAO();

        setTitle("Gestión de Vendedores");
        setSize(600, 400);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new GridLayout(5, 2));

        txtId = new JTextField();
        txtId.setEnabled(false);
        txtNombre = new JTextField();
        txtUsuario = new JTextField();
        txtPassword = new JTextField();

        formPanel.add(new JLabel("ID Vendedor:"));
        formPanel.add(txtId);
        formPanel.add(new JLabel("Nombre:"));
        formPanel.add(txtNombre);
        formPanel.add(new JLabel("Usuario:"));
        formPanel.add(txtUsuario);
        formPanel.add(new JLabel("Password:"));
        formPanel.add(txtPassword);

        JButton btnAgregar = new JButton("Agregar");
        btnAgregar.addActionListener(this::agregarVendedor);
        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.addActionListener(this::eliminarVendedor);
        formPanel.add(btnAgregar);
        formPanel.add(btnEliminar);

        add(formPanel, BorderLayout.NORTH);

        tabla = new JTable();
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        cargarVendedores();

        tabla.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int fila = tabla.getSelectedRow();
                if (fila >= 0) {
                    txtId.setText(tabla.getValueAt(fila, 0).toString());
                    txtNombre.setText(tabla.getValueAt(fila, 1).toString());
                    txtUsuario.setText(tabla.getValueAt(fila, 2).toString());
                    txtPassword.setText(tabla.getValueAt(fila, 3).toString());
                }
            }
        });
    }

    private void cargarVendedores() {
        DefaultTableModel model = new DefaultTableModel(new Object[]{"ID", "Nombre", "Usuario", "Password"}, 0);
        for (Vendedor v : vendedorDAO.listarVendedores()) {
            model.addRow(new Object[]{v.getIdVendedor(), v.getNombre(), v.getUsuario(), v.getPassword()});
        }
        tabla.setModel(model);
    }

    private void agregarVendedor(ActionEvent e) {
        try {
            String nombre = txtNombre.getText();
            String usuario = txtUsuario.getText();
            String password = txtPassword.getText();

            Vendedor v = new Vendedor(nombre, usuario, password);
            if (vendedorDAO.agregarVendedor(v)) {
                JOptionPane.showMessageDialog(this, "Vendedor agregado");
                cargarVendedores();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al agregar vendedor: " + ex.getMessage());
        }
    }

    private void eliminarVendedor(ActionEvent e) {
        int fila = tabla.getSelectedRow();
        if (fila >= 0) {
            int id = (int) tabla.getValueAt(fila, 0);
            if (vendedorDAO.eliminarVendedor(id)) {
                JOptionPane.showMessageDialog(this, "Vendedor eliminado");
                cargarVendedores();
            }
        } else {
            JOptionPane.showMessageDialog(this, "Selecciona un vendedor para eliminar");
        }
    }
}
