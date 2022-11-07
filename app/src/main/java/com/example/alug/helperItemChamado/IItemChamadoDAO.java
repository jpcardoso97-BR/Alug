package com.example.alug.helperItemChamado;

import com.example.alug.model.ItemChamado;

import java.util.List;

public interface IItemChamadoDAO {
    public Boolean salvar(ItemChamado itemChamado);
    public Boolean deletar(ItemChamado itemChamado);
    public List<ItemChamado> listarItemChamado();
}
