package jose.aquino.Hackaton.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class TecnicoDAO {
    public List<Tecnico> listarActivos() throws Exception {
        List<Tecnico> lista = new ArrayList<>();
        String sql = "SELECT id_tecnico, nombre_completo, activo FROM tecnico WHERE activo = 1 ORDER BY nombre_completo";
        try (Connection cn = ConexionDB.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Tecnico t = new Tecnico();
                t.setIdTecnico(rs.getInt("id_tecnico"));
                t.setNombreCompleto(rs.getString("nombre_completo"));
                t.setActivo(rs.getBoolean("activo"));
                lista.add(t);
            }
        }
        return lista;
    }
}
