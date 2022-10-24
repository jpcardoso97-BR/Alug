package com.example.alug.model;

import java.io.Serializable;

public class Brinquedo implements Serializable {
    private Long id;
    private String nomeBrinquedo;
    private String precoBrinquedo;
    private String qtdBrinquedo;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomeBrinquedo() {
        return nomeBrinquedo;
    }

    public void setNomeBrinquedo(String nomeBrinquedo) {
        this.nomeBrinquedo = nomeBrinquedo;
    }

    public String getPrecoBrinquedo() {
        return precoBrinquedo;
    }

    public void setPrecoBrinquedo(String precoBrinquedo) {
        this.precoBrinquedo = precoBrinquedo;
    }

    public String getQtdBrinquedo() {
        return qtdBrinquedo;
    }

    public void setQtdBrinquedo(String qtdBrinquedo) {
        this.qtdBrinquedo = qtdBrinquedo;
    }
}
