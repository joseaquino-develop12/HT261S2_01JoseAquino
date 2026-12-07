package jose.aquino.Hackaton.view;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

import java.io.IOException;

/**
 * Cargador de la vista de reparaciones (capa View).
 */
public class ReparacionViewLoader {

    public static Parent load() throws IOException {
        FXMLLoader loader = new FXMLLoader(ReparacionViewLoader.class.getResource("/jose/aquino/Hackaton/reparacion-view.fxml"));
        return loader.load();
    }
}
