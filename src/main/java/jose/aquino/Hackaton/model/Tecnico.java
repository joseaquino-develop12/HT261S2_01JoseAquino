package jose.aquino.Hackaton.model;

public class Tecnico {
    private int idTecnico;
    private String nombreCompleto;
    private boolean activo;

    public Tecnico() {
    }

    public Tecnico(int idTecnico, String nombreCompleto, boolean activo) {
        this.idTecnico = idTecnico;
        this.nombreCompleto = nombreCompleto;
        this.activo = activo;
    }

    public int getIdTecnico() {
        return idTecnico;
    }

    public void setIdTecnico(int idTecnico) {
        this.idTecnico = idTecnico;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    @Override
    public String toString() {
        return nombreCompleto;
    }
}
