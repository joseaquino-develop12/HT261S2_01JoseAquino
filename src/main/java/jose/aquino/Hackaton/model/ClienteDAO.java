package jose.aquino.Hackaton.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ClienteDAO {
    public Cliente buscarPorDni(String dni) throws Exception {
        String sql = "SELECT dni, nombre_completo, telefono FROM cliente WHERE dni = ?";
        try (Connection cn = ConexionDB.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, dni);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Cliente c = new Cliente();
                    c.setDni(rs.getString("dni"));
                    c.setNombreCompleto(rs.getString("nombre_completo"));
                    c.setTelefono(rs.getString("telefono"));
                    return c;
                }
            }
        }
        return null;
    }

    public void insertarOActualizar(Cliente c) throws Exception {
        String sql = "INSERT INTO cliente(dni, nombre_completo, telefono) VALUES(?,?,?) " +
                     "ON DUPLICATE KEY UPDATE nombre_completo = VALUES(nombre_completo), telefono = VALUES(telefono)";
        try (Connection cn = ConexionDB.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, c.getDni());
            ps.setString(2, c.getNombreCompleto());
            ps.setString(3, c.getTelefono());
            ps.executeUpdate();
        }
    }
}
