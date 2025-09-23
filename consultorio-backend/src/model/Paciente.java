package model;

public class Paciente extends Pessoa {

    private String tipoSanguineo;
    private boolean doador;

    public Paciente() {}

    public Paciente(int id) {
        this.setId(id);
    }

    public String getTipoSanguineo() {
        return tipoSanguineo;
    }

    public void setTipoSanguineo(String tipoSanguineo) {
        this.tipoSanguineo = tipoSanguineo;
    }

    public boolean isDoador() {
        return doador;
    }

    public void setDoador(boolean doador) {
        this.doador = doador;
    }
}
