package ui;

import dao.ClienteDAO;
import model.Cliente;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;

public class ClienteCRUD extends JFrame {

    private JTable tabla;
    private JTextField txtId, txtNombre, txtCedula, txtDireccion, txtTelefono;
    private ClienteDAO clienteDAO;

    public ClienteCRUD() {
        clienteDAO = new ClienteDAO();

        setTitle("Gestión de Clientes");
        setSize(600, 400);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new GridLayout(6, 2));

        txtId = new JTextField();
        txtId.setEnabled(false);
        txtNombre = new JTextField();
        txtCedula = new JTextField();
        txtDireccion = new JTextField();
        txtTelefono = new JTextField();

        formPanel.add(new JLabel("ID Cliente:"));
        formPanel.add(txtId);
        formPanel.add(new JLabel("Nombre:"));
        formPanel.add(txtNombre);
        formPanel.add(new JLabel("Cédula:"));
        formPanel.add(txtCedula);
        formPanel.add(new JLabel("Dirección:"));
        formPanel.add(txtDireccion);
        formPanel.add(new JLabel("Teléfono:"));
        formPanel.add(txtTelefono);

        JButton btnAgregar = new JButton("Agregar");
        btnAgregar.addActionListener(this::agregarCliente);
        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.addActionListener(this::eliminarCliente);
        formPanel.add(btnAgregar);
        formPanel.add(btnEliminar);

        add(formPanel, BorderLayout.NORTH);

        tabla = new JTable();
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        cargarClientes();

        tabla.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int fila = tabla.getSelectedRow();
                if (fila >= 0) {
                    txtId.setText(tabla.getValueAt(fila, 0).toString());
                    txtNombre.setText(tabla.getValueAt(fila, 1).toString());
                    txtCedula.setText(tabla.getValueAt(fila, 2).toString());
                    txtDireccion.setText(tabla.getValueAt(fila, 3).toString());
                    txtTelefono.setText(tabla.getValueAt(fila, 4).toString());
                }
            }
        });
    }

    private void cargarClientes() {
        DefaultTableModel model = new DefaultTableModel(new Object[]{"ID", "Nombre", "Cédula", "Dirección", "Teléfono"}, 0);
        for (Cliente c : clienteDAO.listarClientes()) {
            model.addRow(new Object[]{c.getIdCliente(), c.getNombre(), c.getCedula(), c.getDireccion(), c.getTelefono()});
        }
        tabla.setModel(model);
    }

    private void agregarCliente(ActionEvent e) {
        try {
            String nombre = txtNombre.getText();
            String cedula = txtCedula.getText();
            String direccion = txtDireccion.getText();
            String telefono = txtTelefono.getText();

            Cliente c = new Cliente(nombre, cedula, direccion, telefono);
            if (clienteDAO.agregarCliente(c)) {
                JOptionPane.showMessageDialog(this, "Cliente agregado");
                cargarClientes();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al agregar cliente: " + ex.getMessage());
        }
    }

    private void eliminarCliente(ActionEvent e) {
        int fila = tabla.getSelectedRow();
        if (fila >= 0) {
            int id = (int) tabla.getValueAt(fila, 0);
            if (clienteDAO.eliminarCliente(id)) {
                JOptionPane.showMessageDialog(this, "Cliente eliminado");
                cargarClientes();
            }
        } else {
            JOptionPane.showMessageDialog(this, "Selecciona un cliente para eliminar");
        }
    }
}


