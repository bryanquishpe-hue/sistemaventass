package ui;

import javax.swing.SwingUtilities;

public class MainFactura {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FacturaCRUD().setVisible(true));
    }
}



