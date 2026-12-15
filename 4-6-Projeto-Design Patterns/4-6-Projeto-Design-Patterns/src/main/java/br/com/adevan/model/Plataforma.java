package br.com.adevan.model;

import jakarta.persistence.Embeddable;

@Embeddable
public class Plataforma {

    private String plataforma;
    private String modeloServico;

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public String getModeloServico() {
        return modeloServico;
    }

    public void setModeloServico(String modeloServico) {
        this.modeloServico = modeloServico;
    }
}
