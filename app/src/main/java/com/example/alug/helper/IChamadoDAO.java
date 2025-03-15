package com.example.alug.helper;

import com.example.alug.model.Chamado;

import java.util.List;

public interface IChamadoDAO {
    public Boolean salvar(Chamado chamado);
    public Boolean deletar(Chamado chamado);
    public Boolean atualizar(Chamado chamado);
    public Boolean atualizarValorTotal(Chamado valor);
    public List<Chamado> listar();


}
