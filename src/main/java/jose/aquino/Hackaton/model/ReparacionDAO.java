package jose.aquino.Hackaton.model;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ReparacionDAO {

    public List<Reparacion> listarActivas() throws Exception {
        List<Reparacion> lista = new ArrayList<>();
        String sql = "SELECT r.id_reparacion, r.codigo_reparacion, r.dni_cliente, c.nombre_completo AS nombre_cliente, " +
                "r.id_tipo_dispositivo, t.nombre AS nombre_tipo, r.marca, r.modelo, r.fecha_recepcion, " +
                "r.id_tecnico, te.nombre_completo AS nombre_tecnico, r.problema_reportado, r.diagnostico_tecnico, " +
                "r.estado, r.eliminado_logico " +
                "FROM reparacion r " +
                "JOIN cliente c ON r.dni_cliente = c.dni " +
                "JOIN tipo_dispositivo t ON r.id_tipo_dispositivo = t.id_tipo " +
                "JOIN tecnico te ON r.id_tecnico = te.id_tecnico " +
                "WHERE r.eliminado_logico = 0 " +
                "ORDER BY r.id_reparacion DESC";
        try (Connection cn = ConexionDB.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapRow(rs));
            }
        }
        return lista;
    }

    public void insertar(Reparacion r) throws Exception {
        String sql = "INSERT INTO reparacion(codigo_reparacion, dni_cliente, id_tipo_dispositivo, marca, modelo, " +
                "fecha_recepcion, id_tecnico, problema_reportado, diagnostico_tecnico, estado, eliminado_logico) " +
                "VALUES(?,?,?,?,?,?,?,?,?,?,0)";
        try (Connection cn = ConexionDB.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, r.getCodigoReparacion());
            ps.setString(2, r.getDniCliente());
            ps.setInt(3, r.getIdTipoDispositivo());
            ps.setString(4, r.getMarca());
            ps.setString(5, r.getModelo());
            ps.setDate(6, Date.valueOf(r.getFechaRecepcion()));
            ps.setInt(7, r.getIdTecnico());
            ps.setString(8, r.getProblemaReportado());
            ps.setString(9, r.getDiagnosticoTecnico());
            ps.setString(10, r.getEstado());
            ps.executeUpdate();
        }
    }

    public void actualizar(Reparacion r) throws Exception {
        String sql = "UPDATE reparacion SET codigo_reparacion=?, dni_cliente=?, id_tipo_dispositivo=?, marca=?, modelo=?, " +
                "fecha_recepcion=?, id_tecnico=?, problema_reportado=?, diagnostico_tecnico=?, estado=? " +
                "WHERE id_reparacion=? AND eliminado_logico=0";
        try (Connection cn = ConexionDB.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, r.getCodigoReparacion());
            ps.setString(2, r.getDniCliente());
            ps.setInt(3, r.getIdTipoDispositivo());
            ps.setString(4, r.getMarca());
            ps.setString(5, r.getModelo());
            ps.setDate(6, Date.valueOf(r.getFechaRecepcion()));
            ps.setInt(7, r.getIdTecnico());
            ps.setString(8, r.getProblemaReportado());
            ps.setString(9, r.getDiagnosticoTecnico());
            ps.setString(10, r.getEstado());
            ps.setInt(11, r.getIdReparacion());
            ps.executeUpdate();
        }
    }

    public void eliminarLogico(int idReparacion) throws Exception {
        String sql = "UPDATE reparacion SET eliminado_logico=1 WHERE id_reparacion=?";
        try (Connection cn = ConexionDB.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, idReparacion);
            ps.executeUpdate();
        }
    }

    private Reparacion mapRow(ResultSet rs) throws Exception {
        Reparacion r = new Reparacion();
        r.setIdReparacion(rs.getInt("id_reparacion"));
        r.setCodigoReparacion(rs.getString("codigo_reparacion"));
        r.setDniCliente(rs.getString("dni_cliente"));
        r.setNombreCliente(rs.getString("nombre_cliente"));
        r.setIdTipoDispositivo(rs.getInt("id_tipo_dispositivo"));
        r.setNombreTipoDispositivo(rs.getString("nombre_tipo"));
        r.setMarca(rs.getString("marca"));
        r.setModelo(rs.getString("modelo"));
        java.sql.Date f = rs.getDate("fecha_recepcion");
        r.setFechaRecepcion(f != null ? f.toLocalDate() : null);
        r.setIdTecnico(rs.getInt("id_tecnico"));
        r.setNombreTecnico(rs.getString("nombre_tecnico"));
        r.setProblemaReportado(rs.getString("problema_reportado"));
        r.setDiagnosticoTecnico(rs.getString("diagnostico_tecnico"));
        r.setEstado(rs.getString("estado"));
        r.setEliminadoLogico(rs.getBoolean("eliminado_logico"));
        return r;
    }
}
