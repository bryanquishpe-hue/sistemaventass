package dao;

import db.Conexion;
import model.DetalleFactura;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DetalleFacturaDAO {

    public List<DetalleFactura> listarDetalles(int idFactura) {
        List<DetalleFactura> lista = new ArrayList<>();
        String sql = "SELECT * FROM detalleFactura WHERE idFactura = ?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idFactura);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                DetalleFactura d = new DetalleFactura(
                        rs.getInt("idDetalle"),
                        rs.getInt("idFactura"),
                        rs.getInt("idProducto"),
                        rs.getInt("cantidad"),
                        rs.getDouble("subtotal")
                );
                lista.add(d);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar detalleFactura: " + e.getMessage());
        }
        return lista;
    }

    public boolean agregarDetalle(DetalleFactura d) {
        String sql = "INSERT INTO detalleFactura (idFactura, idProducto, cantidad, subtotal) VALUES (?, ?, ?, ?)";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, d.getIdFactura());
            ps.setInt(2, d.getIdProducto());
            ps.setInt(3, d.getCantidad());
            ps.setDouble(4, d.getSubtotal());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error al agregar detalleFactura: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminarDetalle(int idDetalle) {
        String sql = "DELETE FROM detalleFactura WHERE idDetalle = ?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idDetalle);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error al eliminar detalleFactura: " + e.getMessage());
            return false;
        }
    }
}



