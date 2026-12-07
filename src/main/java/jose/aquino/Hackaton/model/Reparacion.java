package jose.aquino.Hackaton.model;

import java.time.LocalDate;

public class Reparacion {
    private int idReparacion;
    private String codigoReparacion;
    private String dniCliente;
    private String nombreCliente;
    private int idTipoDispositivo;
    private String nombreTipoDispositivo;
    private String marca;
    private String modelo;
    private LocalDate fechaRecepcion;
    private int idTecnico;
    private String nombreTecnico;
    private String problemaReportado;
    private String diagnosticoTecnico;
    private String estado;
    private boolean eliminadoLogico;

    public Reparacion() {
    }

    public int getIdReparacion() {
        return idReparacion;
    }

    public void setIdReparacion(int idReparacion) {
        this.idReparacion = idReparacion;
    }

    public String getCodigoReparacion() {
        return codigoReparacion;
    }

    public void setCodigoReparacion(String codigoReparacion) {
        this.codigoReparacion = codigoReparacion;
    }

    public String getDniCliente() {
        return dniCliente;
    }

    public void setDniCliente(String dniCliente) {
        this.dniCliente = dniCliente;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public int getIdTipoDispositivo() {
        return idTipoDispositivo;
    }

    public void setIdTipoDispositivo(int idTipoDispositivo) {
        this.idTipoDispositivo = idTipoDispositivo;
    }

    public String getNombreTipoDispositivo() {
        return nombreTipoDispositivo;
    }

    public void setNombreTipoDispositivo(String nombreTipoDispositivo) {
        this.nombreTipoDispositivo = nombreTipoDispositivo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public LocalDate getFechaRecepcion() {
        return fechaRecepcion;
    }

    public void setFechaRecepcion(LocalDate fechaRecepcion) {
        this.fechaRecepcion = fechaRecepcion;
    }

    public int getIdTecnico() {
        return idTecnico;
    }

    public void setIdTecnico(int idTecnico) {
        this.idTecnico = idTecnico;
    }

    public String getNombreTecnico() {
        return nombreTecnico;
    }

    public void setNombreTecnico(String nombreTecnico) {
        this.nombreTecnico = nombreTecnico;
    }

    public String getProblemaReportado() {
        return problemaReportado;
    }

    public void setProblemaReportado(String problemaReportado) {
        this.problemaReportado = problemaReportado;
    }

    public String getDiagnosticoTecnico() {
        return diagnosticoTecnico;
    }

    public void setDiagnosticoTecnico(String diagnosticoTecnico) {
        this.diagnosticoTecnico = diagnosticoTecnico;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public boolean isEliminadoLogico() {
        return eliminadoLogico;
    }

    public void setEliminadoLogico(boolean eliminadoLogico) {
        this.eliminadoLogico = eliminadoLogico;
    }
}
