package br.edu.fatecpg.gestao.model;

public class Tarefas {

    private String nomeTarefa;
    private boolean statusTarefa;

    public Tarefas(String nomeTarefa, boolean statusTarefa) {
        this.nomeTarefa = nomeTarefa;
        this.statusTarefa = statusTarefa;
    }

    public String getNomeTarefa() {
        return nomeTarefa;
    }

    public void setNomeTarefa(String nomeTarefa) {
        this.nomeTarefa = nomeTarefa;
    }

    public boolean isStatusTarefa() {
        return statusTarefa;
    }

    public void setStatusTarefa(boolean statusTarefa) {
        this.statusTarefa = statusTarefa;
    }
}
