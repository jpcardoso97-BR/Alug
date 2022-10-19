package com.example.alug.helperBrinquedo;

import com.example.alug.model.Brinquedo;

import java.util.List;

public interface IBrinquedoDAO {
    public Boolean salvar(Brinquedo brinquedo);
    public Boolean deletar(Brinquedo brinquedo);
    public Boolean atualizar(Brinquedo brinquedo);
    public List<Brinquedo> listarBrinquedo();
}
