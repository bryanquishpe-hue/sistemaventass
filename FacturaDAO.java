package dao;

import db.Conexion;
import model.Factura;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FacturaDAO {

    public List<Factura> listarFacturas() {
        List<Factura> lista = new ArrayList<>();
        String sql = "SELECT idFactura, fecha, idCliente, idVendedor FROM factura";
        try (Connection con = Conexion.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Factura f = new Factura(
                        rs.getInt("idFactura"),
                        rs.getDate("fecha"),
                        rs.getInt("idCliente"),
                        rs.getInt("idVendedor")
                );
                lista.add(f);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar facturas: " + e.getMessage());
        }
        return lista;
    }

    public boolean agregarFactura(Factura f) {
        String sql = "INSERT INTO factura (fecha, idCliente, idVendedor) VALUES (?, ?, ?)";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDate(1, new java.sql.Date(f.getFecha().getTime()));
            ps.setInt(2, f.getIdCliente());
            ps.setInt(3, f.getIdVendedor());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error al agregar factura: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminarFactura(int id) {
        String sql = "DELETE FROM factura WHERE idFactura = ?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error al eliminar factura: " + e.getMessage());
            return false;
        }
    }
}




