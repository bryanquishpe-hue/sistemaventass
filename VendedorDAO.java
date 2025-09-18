package dao;

import db.Conexion;
import model.Vendedor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VendedorDAO {

    public List<Vendedor> listarVendedores() {
        List<Vendedor> lista = new ArrayList<>();
        String sql = "SELECT * FROM vendedor";
        try (Connection con = Conexion.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Vendedor v = new Vendedor(
                        rs.getInt("idVendedor"),
                        rs.getString("nombre"),
                        rs.getString("usuario"),
                        rs.getString("password")
                );
                lista.add(v);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar vendedores: " + e.getMessage());
        }
        return lista;
    }

    public boolean agregarVendedor(Vendedor v) {
        String sql = "INSERT INTO vendedor (nombre, usuario, password) VALUES (?, ?, ?)";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, v.getNombre());
            ps.setString(2, v.getUsuario());
            ps.setString(3, v.getPassword());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error al agregar vendedor: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminarVendedor(int id) {
        String sql = "DELETE FROM vendedor WHERE idVendedor = ?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error al eliminar vendedor: " + e.getMessage());
            return false;
        }
    }
}

