package jose.aquino.Hackaton.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class TipoDispositivoDAO {
    public List<TipoDispositivo> listar() throws Exception {
        List<TipoDispositivo> lista = new ArrayList<>();
        String sql = "SELECT id_tipo, nombre FROM tipo_dispositivo ORDER BY nombre";
        try (Connection cn = ConexionDB.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                TipoDispositivo t = new TipoDispositivo();
                t.setIdTipo(rs.getInt("id_tipo"));
                t.setNombre(rs.getString("nombre"));
                lista.add(t);
            }
        }
        return lista;
    }
}
