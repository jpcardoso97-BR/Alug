package com.example.alug.model;

public class ItemChamado {
    private int idChamado;
    private String nomeBrinquedo;
    private double precoBrinquedo;
    private int qtdBrinquedo;
    private int idBrinquedo;
    private int idItemChamado;

    public ItemChamado() {
    }

    public String getNomeBrinquedo() {
        return nomeBrinquedo;
    }

    public void setNomeBrinquedo(String nomeBrinquedo) {
        this.nomeBrinquedo = nomeBrinquedo;
    }

    public double getPrecoBrinquedo() {
        return precoBrinquedo;
    }

    public void setPrecoBrinquedo(double precoBrinquedo) {
        this.precoBrinquedo = precoBrinquedo;
    }

    public int getQtdBrinquedo() {
        return qtdBrinquedo;
    }

    public void setQtdBrinquedo(int qtdBrinquedo) {
        this.qtdBrinquedo = qtdBrinquedo;
    }

    public int getIdChamado() {
        return idChamado;
    }

    public void setIdChamado(int idChamado) {
        this.idChamado = idChamado;
    }

    public int getIdBrinquedo() {
        return idBrinquedo;
    }

    public void setIdBrinquedo(int idBrinquedo) {
        this.idBrinquedo = idBrinquedo;
    }

    public int getIdItemChamado() {
        return idItemChamado;
    }

    public void setIdItemChamado(int idItemChamado) {
        this.idItemChamado = idItemChamado;
    }
}
