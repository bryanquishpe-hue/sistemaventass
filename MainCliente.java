package ui;

import javax.swing.SwingUtilities;

public class MainCliente {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ClienteCRUD().setVisible(true));
    }
}


