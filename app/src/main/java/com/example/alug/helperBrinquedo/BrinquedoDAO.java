package com.example.alug.helperBrinquedo;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.example.alug.helper.DbHelper;
import com.example.alug.model.Brinquedo;
import com.example.alug.model.Chamado;

import java.util.ArrayList;
import java.util.List;

public class BrinquedoDAO implements IBrinquedoDAO{

    private SQLiteDatabase escreveBrinquedo;
    private SQLiteDatabase leBrinquedo;

    public BrinquedoDAO(Context context){
        DbHelper db = new DbHelper(context);
        escreveBrinquedo = db.getWritableDatabase();
        leBrinquedo = db.getReadableDatabase();
    }

    @Override
    public Boolean salvar(Brinquedo brinquedo) {
        ContentValues cv = new ContentValues();
        cv.put("nome", brinquedo.getNomeBrinquedo());
        cv.put("preco", brinquedo.getPrecoBrinquedo());

        try {
            escreveBrinquedo.insert(DbHelper.TABELA_BRINQUEDOS, null, cv);
            Log.e("INFO", "salvo com sucesso");
        }catch (Exception e){
            Log.e("INFO", "Erro ao salvar" + e.getMessage());
        }
        return true;
    }

    @Override
    public Boolean deletar(Brinquedo brinquedo) {
        try {
            String [] args = {brinquedo.getId().toString()};
            escreveBrinquedo.delete(DbHelper.TABELA_BRINQUEDOS, "id=?", args);
            Log.e("INFO", "brinquedo removido com sucesso");
        }catch (Exception e){
            Log.e("INFO", "Erro ao remover brinquedo" + e.getMessage());
            return false;
        }

        return true;
    }

    @Override
    public Boolean atualizar(Brinquedo brinquedo) {
        ContentValues cv = new ContentValues();
        cv.put("nomeBrinquedo", brinquedo.getNomeBrinquedo());
        cv.put("precoBrinquedo", brinquedo.getPrecoBrinquedo());

        try {
            String [] args = {brinquedo.getId().toString()};
            escreveBrinquedo.update(DbHelper.TABELA_BRINQUEDOS, cv, "id=?", args);
            Log.e("INFO", "brinquedo atualizado com sucesso");
        }catch (Exception e){
            Log.e("INFO", "Erro ao atualizar brinquedo" + e.getMessage());
        }

        return true;
    }

    @Override
    public List<Brinquedo> listarBrinquedo() {
        List<Brinquedo> brinquedos = new ArrayList<>();

        String sql  = "SELECT * FROM " + DbHelper.TABELA_BRINQUEDOS + " ;";
        Cursor c = leBrinquedo.rawQuery(sql, null);

        while (c.moveToNext()) {
            Brinquedo brinquedo = new Brinquedo();

            @SuppressLint("Range") Long id = c.getLong(c.getColumnIndex("id"));
            @SuppressLint("Range") String nomeBrinquedo = c.getString(c.getColumnIndex("nome"));
            @SuppressLint("Range") String precoBrinquedo = c.getString(c.getColumnIndex("preco"));

            brinquedo.setId(id);
            brinquedo.setNomeBrinquedo(nomeBrinquedo);
            brinquedo.setPrecoBrinquedo(precoBrinquedo);

            brinquedos.add(brinquedo);
        }

        return brinquedos;
    }
}
