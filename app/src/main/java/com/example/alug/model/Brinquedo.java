package com.example.alug.model;

import java.io.Serializable;

public class Brinquedo implements Serializable {
    private int id;
    private String nomeBrinquedo;
    private String precoBrinquedo;

    public int getId() {
        return id;
    }

    public void setId(int id) {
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
