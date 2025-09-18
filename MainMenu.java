package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class MainMenu extends JFrame {

    public MainMenu() {
        setTitle("Sistema de Ventas - Menú Principal");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5, 1, 10, 10));

        JButton btnClientes = new JButton("Gestión de Clientes");
        btnClientes.addActionListener(this::abrirClientes);

        JButton btnVendedores = new JButton("Gestión de Vendedores");
        btnVendedores.addActionListener(this::abrirVendedores);

        JButton btnProductos = new JButton("Gestión de Productos");
        btnProductos.addActionListener(this::abrirProductos);

        JButton btnFacturas = new JButton("Gestión de Facturas");
        btnFacturas.addActionListener(this::abrirFacturas);

        JButton btnDetalle = new JButton("Gestión de Detalle de Factura");
        btnDetalle.addActionListener(this::abrirDetalle);

        add(btnClientes);
        add(btnVendedores);
        add(btnProductos);
        add(btnFacturas);
        add(btnDetalle);
    }

    private void abrirClientes(ActionEvent e) {
        new ClienteCRUD().setVisible(true);
    }

    private void abrirVendedores(ActionEvent e) {
        new VendedorCRUD().setVisible(true);
    }

    private void abrirProductos(ActionEvent e) {
        new ProductoCRUD().setVisible(true);
    }

    private void abrirFacturas(ActionEvent e) {
        new FacturaCRUD().setVisible(true);
    }

    private void abrirDetalle(ActionEvent e) {
        new DetalleFacturaCRUD().setVisible(true);
    }
}

