package jose.aquino.Hackaton.model;

import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.view.JasperViewer;

import java.io.InputStream;
import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;

public class ReporteService {

    public void generarReporteReparaciones() throws Exception {
        // Requiere archivo reporte_reparaciones.jrxml en resources
        try (Connection cn = ConexionDB.getConnection();
             InputStream is = getClass().getResourceAsStream("/reporte_reparaciones.jrxml")) {
            if (is == null) {
                throw new IllegalStateException("No se encontro reporte_reparaciones.jrxml en resources.");
            }
            JasperReport jasperReport = JasperCompileManager.compileReport(is);
            Map<String, Object> params = new HashMap<>();
            JasperPrint print = JasperFillManager.fillReport(jasperReport, params, cn);
            JasperViewer.viewReport(print, false); // abre visor
        }
    }
}
