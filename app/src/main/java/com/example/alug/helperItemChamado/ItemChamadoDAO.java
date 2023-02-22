package com.example.alug.helperItemChamado;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.example.alug.helper.DbHelper;
import com.example.alug.model.Brinquedo;
import com.example.alug.model.ItemChamado;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

public class ItemChamadoDAO implements IItemChamadoDAO{

    private SQLiteDatabase escreveItemChamado;
    private SQLiteDatabase leItemChamado;

    public ItemChamadoDAO(Context context){
        DbHelper db = new DbHelper(context);
        escreveItemChamado = db.getWritableDatabase();
        leItemChamado = db.getReadableDatabase();
    }

    @Override
    public Boolean salvar(ItemChamado itemChamado) {
        ContentValues cv = new ContentValues();
        cv.put("nome", itemChamado.getNomeBrinquedo());
        cv.put("preco", itemChamado.getPrecoBrinquedo());
        cv.put("qtd", itemChamado.getQtdBrinquedo());
        cv.put("idChamado", itemChamado.getIdChamado());
        cv.put("idBrinquedo", itemChamado.getIdBrinquedo());

        try {
            escreveItemChamado.insert(DbHelper.TABELA_ITEM_CHAMADO, null, cv);
            Log.e("INFO", "salvo com sucesso");
        }catch (Exception e){
            Log.e("INFO", "Erro ao salvar" + e.getMessage());
        }
        return true;

    }

    @Override
    public Boolean deletar(int idchamado) {

       try {
            String [] args = {String.valueOf(idchamado)};
            escreveItemChamado.delete(DbHelper.TABELA_ITEM_CHAMADO, "idChamado=?", args);
            Log.e("INFO", "brinquedo removido com sucesso");
        }catch (Exception e){
            Log.e("INFO", "Erro ao remover brinquedo" + e.getMessage());
            return false;
        }

        return true;
    }

    @Override
    public Boolean deletarItem(ItemChamado idtemchamado) {

        try {
            String [] args = {String.valueOf(idtemchamado.getIdItemChamado())};
            escreveItemChamado.delete(DbHelper.TABELA_ITEM_CHAMADO, "id=?", args);
            Log.e("INFO", "brinquedo removido com sucesso");
        }catch (Exception e){
            Log.e("INFO", "Erro ao remover brinquedo" + e.getMessage());
            return false;
        }

        return true;
    }

    @Override
    public List<ItemChamado> listarItemChamado() {

        List<ItemChamado> itemChamados = new ArrayList<>();

        String sql  = "SELECT * FROM " + DbHelper.TABELA_ITEM_CHAMADO + " ;";
        Cursor c = leItemChamado.rawQuery(sql, null);

        while (c.moveToNext()) {
            ItemChamado itemChamado = new ItemChamado();

            @SuppressLint("Range") int id = c.getInt(c.getColumnIndex("id"));
            @SuppressLint("Range") String nome = c.getString(c.getColumnIndex("nome"));
            @SuppressLint("Range") double precoBrinquedo = Double.parseDouble(c.getString(c.getColumnIndex("preco")));
            @SuppressLint("Range") int qtdBrinquedo = Integer.parseInt(c.getString(c.getColumnIndex("qtd")));
            @SuppressLint("Range") int idChamado = Integer.parseInt(c.getString(c.getColumnIndex("idChamado")));
            @SuppressLint("Range") int idBrinquedo = Integer.parseInt(c.getString(c.getColumnIndex("idBrinquedo")));

            itemChamado.setIdItemChamado(id);
            itemChamado.setNomeBrinquedo(nome);
            itemChamado.setPrecoBrinquedo(precoBrinquedo);
            itemChamado.setQtdBrinquedo(qtdBrinquedo);
            itemChamado.setIdChamado(idChamado);
            itemChamado.setIdBrinquedo(idBrinquedo);

            itemChamados.add(itemChamado);
        }

            return itemChamados;
    }

    public List<ItemChamado> listarBrinquedoPDF(int idChamado) {

        List<ItemChamado> itemChamados = new ArrayList<>();

        DecimalFormat format = new DecimalFormat("0.#");

        String sql  = "SELECT * FROM " + DbHelper.TABELA_ITEM_CHAMADO + " WHERE idChamado  = " + idChamado;
        Cursor c = leItemChamado.rawQuery(sql, null);

        while (c.moveToNext()) {
            ItemChamado itemChamado = new ItemChamado();

            @SuppressLint("Range") String nomeBrinquedo = c.getString(c.getColumnIndex("nome"));
            @SuppressLint("Range") double precoBrinquedo = Double.parseDouble(c.getString(c.getColumnIndex("preco")));
            @SuppressLint("Range") int qtdBrinquedo = Integer.parseInt(c.getString(c.getColumnIndex("qtd")));
            @SuppressLint("Range") int idItemChamado = Integer.parseInt(c.getString(c.getColumnIndex("id")));


            itemChamado.setNomeBrinquedo(nomeBrinquedo);
            itemChamado.setPrecoBrinquedo(precoBrinquedo);
            itemChamado.setQtdBrinquedo(qtdBrinquedo);
            itemChamado.setIdItemChamado(idItemChamado);

            itemChamados.add(itemChamado);
        }

        return itemChamados;
    }

}
