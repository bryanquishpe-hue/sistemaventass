package ui;

import javax.swing.SwingUtilities;

public class MainDetalleFactura {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DetalleFacturaCRUD().setVisible(true));
    }
}

