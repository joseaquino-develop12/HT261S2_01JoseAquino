package jose.aquino.Hackaton.controller;

import jose.aquino.Hackaton.model.Cliente;
import jose.aquino.Hackaton.model.ClienteDAO;
import jose.aquino.Hackaton.model.Reparacion;
import jose.aquino.Hackaton.model.ReparacionDAO;
import jose.aquino.Hackaton.model.Tecnico;
import jose.aquino.Hackaton.model.TecnicoDAO;
import jose.aquino.Hackaton.model.TipoDispositivo;
import jose.aquino.Hackaton.model.TipoDispositivoDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class ReparacionController {

    @FXML private TextField txtCodigo;
    @FXML private TextField txtDni;
    @FXML private TextField txtNombreCliente;
    @FXML private ComboBox<TipoDispositivo> cmbTipoDispositivo;
    @FXML private TextField txtMarca;
    @FXML private TextField txtModelo;
    @FXML private DatePicker dpFechaRecepcion;
    @FXML private ComboBox<Tecnico> cmbTecnico;
    @FXML private TextField txtProblema;
    @FXML private TextField txtDiagnostico;
    @FXML private RadioButton rbRegistrado;
    @FXML private RadioButton rbProceso;
    @FXML private RadioButton rbTerminado;
    @FXML private CheckBox chkGarantia;
    @FXML private TableView<Reparacion> tblReparaciones;
    @FXML private TableColumn<Reparacion, String> colCodigo;
    @FXML private TableColumn<Reparacion, String> colDni;
    @FXML private TableColumn<Reparacion, String> colCliente;
    @FXML private TableColumn<Reparacion, String> colTipo;
    @FXML private TableColumn<Reparacion, String> colMarca;
    @FXML private TableColumn<Reparacion, String> colModelo;
    @FXML private TableColumn<Reparacion, String> colEstado;

    private final ObservableList<Reparacion> lista = FXCollections.observableArrayList();
    private final ReparacionDAO reparacionDAO = new ReparacionDAO();
    private final TipoDispositivoDAO tipoDAO = new TipoDispositivoDAO();
    private final TecnicoDAO tecnicoDAO = new TecnicoDAO();
    private final ClienteDAO clienteDAO = new ClienteDAO();

    private Reparacion seleccionActual = null;

    @FXML
    public void initialize() {
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigoReparacion"));
        colDni.setCellValueFactory(new PropertyValueFactory<>("dniCliente"));
        colCliente.setCellValueFactory(new PropertyValueFactory<>("nombreCliente"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("nombreTipoDispositivo"));
        colMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));
        colModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        tblReparaciones.setItems(lista);

        cargarCombos();
        cargarTabla();

        tblReparaciones.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null) cargarFormulario(newSel);
        });
    }

    private void cargarCombos() {
        try {
            cmbTipoDispositivo.getItems().setAll(tipoDAO.listar());
            cmbTecnico.getItems().setAll(tecnicoDAO.listarActivos());
        } catch (Exception e) {
            mostrarAlerta("Error", "No se pudieron cargar combos: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    private void cargarTabla() {
        try {
            lista.setAll(reparacionDAO.listarActivas());
        } catch (Exception e) {
            mostrarAlerta("Error", "No se pudo listar reparaciones: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    private void cargarFormulario(Reparacion r) {
        seleccionActual = r;
        txtCodigo.setText(r.getCodigoReparacion());
        txtDni.setText(r.getDniCliente());
        txtNombreCliente.setText(r.getNombreCliente());
        txtMarca.setText(r.getMarca());
        txtModelo.setText(r.getModelo());
        dpFechaRecepcion.setValue(r.getFechaRecepcion());
        txtProblema.setText(r.getProblemaReportado());
        txtDiagnostico.setText(r.getDiagnosticoTecnico());
        // seleccionar combos por id
        for (TipoDispositivo t : cmbTipoDispositivo.getItems()) {
            if (t.getIdTipo() == r.getIdTipoDispositivo()) { cmbTipoDispositivo.getSelectionModel().select(t); break; }
        }
        for (Tecnico t : cmbTecnico.getItems()) {
            if (t.getIdTecnico() == r.getIdTecnico()) { cmbTecnico.getSelectionModel().select(t); break; }
        }
        if ("En proceso".equalsIgnoreCase(r.getEstado())) rbProceso.setSelected(true);
        else if ("Terminado".equalsIgnoreCase(r.getEstado())) rbTerminado.setSelected(true);
        else rbRegistrado.setSelected(true);
    }

    @FXML
    private void onNuevo() {
        limpiarFormulario();
        seleccionActual = null;
        tblReparaciones.getSelectionModel().clearSelection();
    }

    @FXML
    private void onGuardar() {
        try {
            Reparacion r = buildFromForm();
            if (r == null) return;
            // asegurar cliente
            Cliente c = new Cliente(txtDni.getText().trim(), txtNombreCliente.getText().trim(), null);
            clienteDAO.insertarOActualizar(c);
            reparacionDAO.insertar(r);
            cargarTabla();
            limpiarFormulario();
            mostrarAlerta("OK", "Reparacion registrada.", Alert.AlertType.INFORMATION);
        } catch (Exception e) {
            mostrarAlerta("Error", "No se pudo guardar: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void onActualizar() {
        if (seleccionActual == null) {
            mostrarAlerta("Aviso", "Selecciona una reparacion de la tabla.", Alert.AlertType.WARNING);
            return;
        }
        try {
            Reparacion r = buildFromForm();
            if (r == null) return;
            r.setIdReparacion(seleccionActual.getIdReparacion());
            Cliente c = new Cliente(txtDni.getText().trim(), txtNombreCliente.getText().trim(), null);
            clienteDAO.insertarOActualizar(c);
            reparacionDAO.actualizar(r);
            cargarTabla();
            mostrarAlerta("OK", "Reparacion actualizada.", Alert.AlertType.INFORMATION);
        } catch (Exception e) {
            mostrarAlerta("Error", "No se pudo actualizar: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void onEliminar() {
        if (seleccionActual == null) {
            mostrarAlerta("Aviso", "Selecciona una reparacion de la tabla.", Alert.AlertType.WARNING);
            return;
        }
        Alert conf = new Alert(Alert.AlertType.CONFIRMATION, "Eliminar logicamente este registro?", ButtonType.YES, ButtonType.NO);
        conf.showAndWait();
        if (conf.getResult() == ButtonType.YES) {
            try {
                reparacionDAO.eliminarLogico(seleccionActual.getIdReparacion());
                cargarTabla();
                limpiarFormulario();
                seleccionActual = null;
            } catch (Exception e) {
                mostrarAlerta("Error", "No se pudo eliminar: " + e.getMessage(), Alert.AlertType.ERROR);
            }
        }
    }

    private Reparacion buildFromForm() {
        if (txtCodigo.getText().isBlank() || txtDni.getText().isBlank() || txtNombreCliente.getText().isBlank()
                || cmbTipoDispositivo.getValue() == null || txtMarca.getText().isBlank() || txtModelo.getText().isBlank()
                || dpFechaRecepcion.getValue() == null || cmbTecnico.getValue() == null || txtProblema.getText().isBlank()) {
            mostrarAlerta("Validacion", "Completa los campos obligatorios (codigo, DNI, nombre, tipo, marca, modelo, fecha, tecnico, problema).", Alert.AlertType.WARNING);
            return null;
        }
        Reparacion r = new Reparacion();
        r.setCodigoReparacion(txtCodigo.getText().trim());
        r.setDniCliente(txtDni.getText().trim());
        r.setIdTipoDispositivo(cmbTipoDispositivo.getValue().getIdTipo());
        r.setMarca(txtMarca.getText().trim());
        r.setModelo(txtModelo.getText().trim());
        r.setFechaRecepcion(dpFechaRecepcion.getValue());
        r.setIdTecnico(cmbTecnico.getValue().getIdTecnico());
        r.setProblemaReportado(txtProblema.getText().trim());
        r.setDiagnosticoTecnico(txtDiagnostico.getText().trim());
        if (rbProceso.isSelected()) r.setEstado("En proceso");
        else if (rbTerminado.isSelected()) r.setEstado("Terminado");
        else r.setEstado("Registrado");
        return r;
    }

    private void limpiarFormulario() {
        txtCodigo.clear();
        txtDni.clear();
        txtNombreCliente.clear();
        cmbTipoDispositivo.getSelectionModel().clearSelection();
        txtMarca.clear();
        txtModelo.clear();
        dpFechaRecepcion.setValue(null);
        cmbTecnico.getSelectionModel().clearSelection();
        txtProblema.clear();
        txtDiagnostico.clear();
        rbRegistrado.setSelected(true);
        chkGarantia.setSelected(false);
    }

    private void mostrarAlerta(String titulo, String msg, Alert.AlertType tipo) {
        Alert a = new Alert(tipo, msg, ButtonType.OK);
        a.setTitle(titulo);
        a.showAndWait();
    }
}
