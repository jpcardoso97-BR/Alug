package com.example.alug.model;

import java.io.Serializable;

public class Brinquedo implements Serializable {
    private Long id;
    private String nomeBrinquedo;
    private String precoBrinquedo;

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

}
