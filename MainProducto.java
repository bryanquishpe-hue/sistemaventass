package ui;

import javax.swing.SwingUtilities;

public class MainProducto {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ProductoCRUD().setVisible(true));
    }
}

