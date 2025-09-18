package ui;

import javax.swing.SwingUtilities;

public class MainVendedor {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VendedorCRUD().setVisible(true));
    }
}

