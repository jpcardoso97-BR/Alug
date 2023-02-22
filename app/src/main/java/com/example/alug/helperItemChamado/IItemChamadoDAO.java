package com.example.alug.helperItemChamado;

import com.example.alug.model.ItemChamado;

import java.util.List;

public interface IItemChamadoDAO {
    public Boolean salvar(ItemChamado itemChamado);
    public Boolean deletar(int idchamado);

    public Boolean deletarItem(ItemChamado iditemChamado);
    public List<ItemChamado> listarItemChamado();
}
