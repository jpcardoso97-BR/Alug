package com.example.alug.helper;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.example.alug.model.Chamado;

import java.util.ArrayList;
import java.util.List;

public class ChamadoDAO implements IChamadoDAO{

    private SQLiteDatabase escreve;
    private SQLiteDatabase le;

    public ChamadoDAO(Context context){
        DbHelper db = new DbHelper(context);
        escreve = db.getWritableDatabase();
        le = db.getReadableDatabase();
    }

    @Override
    public Boolean salvar(Chamado chamado) {
        ContentValues cv = new ContentValues();
        cv.put("nome", chamado.getNomeCliente());
        cv.put("endereco", chamado.getEndereco());
        cv.put("telefone", chamado.getTelefone());

        try {
            escreve.insert(DbHelper.TABELA_CHAMADOS, null, cv);
            Log.e("INFO", "salvo com sucesso");
        }catch (Exception e){
            Log.e("INFO", "Erro ao salvar" + e.getMessage());
        }
        return true;
    }

    @Override
    public Boolean deletar(Chamado chamado) {

        try {
            String [] args = {chamado.getId().toString()};
            escreve.delete(DbHelper.TABELA_CHAMADOS, "id=?", args);
            Log.e("INFO", "chamado removida com sucesso");
        }catch (Exception e){
            Log.e("INFO", "Erro ao remover chamado" + e.getMessage());
            return false;
        }

        return true;
    }

    @Override
    public Boolean atualizar(Chamado chamado) {

        ContentValues cv = new ContentValues();
        cv.put("nome", chamado.getNomeCliente());
        cv.put("endereco", chamado.getEndereco());
        cv.put("telefone", chamado.getTelefone());

        try {
            String [] args = {chamado.getId().toString()};
            escreve.update(DbHelper.TABELA_CHAMADOS, cv, "id=?", args);
            Log.e("INFO", "chamado atualizado com sucesso");
        }catch (Exception e){
            Log.e("INFO", "Erro ao atualizar chamado" + e.getMessage());
        }

        return true;
    }

    @Override
    public List<Chamado> listar() {

        List<Chamado> chamados = new ArrayList<>();

        String sql  = "SELECT * FROM " + DbHelper.TABELA_CHAMADOS + " ;";
        Cursor c = le.rawQuery(sql, null);

        while (c.moveToNext()) {
            Chamado chamado = new Chamado();

            @SuppressLint("Range") Long id = c.getLong(c.getColumnIndex("id"));
            @SuppressLint("Range") String nomeCliente = c.getString(c.getColumnIndex("nomeCliente"));
            @SuppressLint("Range") String endereco = c.getString(c.getColumnIndex("enderecoCliente"));
            @SuppressLint("Range") String telefone = c.getString(c.getColumnIndex("telefoneCliente"));

            chamado.setId(id);
            chamado.setNomeCliente(nomeCliente);
            chamado.setEndereco(endereco);
            chamado.setTelefone(telefone);

            chamados.add(chamado);
        }
            return chamados;
    }
}
