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
        cv.put("complemento", chamado.getComplemento());
        cv.put("telefone", chamado.getTelefone());
        cv.put("data", chamado.getData());
        cv.put("horaInicio", chamado.getHoraInicio());
        cv.put("horaFim", chamado.getHoraFim());
        cv.put("dataVencimento", chamado.getDataVencimento());
        cv.put("valorTotal", chamado.getValorTotal());
        cv.put("numeroMonitores", chamado.getNumeroMonitores());
        cv.put("valorTransporte", chamado.getValorTransporte());
        cv.put("desconto", chamado.getDesconto());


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
        cv.put("complemento", chamado.getComplemento());
        cv.put("telefone", chamado.getTelefone());
        cv.put("data", chamado.getData());
        cv.put("horaInicio", chamado.getHoraInicio());
        cv.put("horaFim", chamado.getHoraFim());
        cv.put("dataVencimento", chamado.getDataVencimento());
        cv.put("numeroMonitores", chamado.getNumeroMonitores());
        cv.put("valorTransporte", chamado.getValorTransporte());
        cv.put("desconto", chamado.getDesconto());
        cv.put("valorTotal", chamado.getValorTotal());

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
    public Boolean atualizarValorTotal(Chamado chamado) {
        ContentValues cv = new ContentValues();
        cv.put("valorTotal", chamado.getValorTotal());
        
        try{
            String [] args = {chamado.getId().toString()};
            escreve.update(DbHelper.TABELA_CHAMADOS, cv, "id=?", args);
            Log.e("INFO", "valor total atualizado com sucesso");
        }catch (Exception e){
            Log.e("INFO", "Erro ao atualizar valor Total" + e.getMessage());
        }

        return null;
    }

    @SuppressLint("Range")
    public int getIDChamado(){

        String sql  = "SELECT id FROM " + DbHelper.TABELA_CHAMADOS;
        Cursor c = le.rawQuery(sql, null);

        int idChamado = 0;

        c.moveToLast();
        idChamado = c.getInt(c.getColumnIndex("id"));

        return idChamado;
    }

    @Override
    public List<Chamado> listar() {

        List<Chamado> chamados = new ArrayList<>();

        StringBuilder sqlOrdem = new StringBuilder();
        sqlOrdem.append("SELECT * FROM ");
        sqlOrdem.append(DbHelper.TABELA_CHAMADOS);
        sqlOrdem.append(" ORDER BY ");
        sqlOrdem.append("id DESC");

        String sql  = "SELECT * FROM " + DbHelper.TABELA_CHAMADOS + ";";
        Cursor c = le.rawQuery(String.valueOf(sqlOrdem), null);

        while (c.moveToNext()) {
            Chamado chamado = new Chamado();

            @SuppressLint("Range") Long id = c.getLong(c.getColumnIndex("id"));
            @SuppressLint("Range") String nomeCliente = c.getString(c.getColumnIndex("nome"));
            @SuppressLint("Range") String endereco = c.getString(c.getColumnIndex("endereco"));
            @SuppressLint("Range") String complemento = c.getString(c.getColumnIndex("complemento"));
            @SuppressLint("Range") String telefone = c.getString(c.getColumnIndex("telefone"));
            @SuppressLint("Range") String data = c.getString(c.getColumnIndex("data"));
            @SuppressLint("Range") String horaInicio = c.getString(c.getColumnIndex("horaInicio"));
            @SuppressLint("Range") String horaFim = c.getString(c.getColumnIndex("horaFim"));
            @SuppressLint("Range") String dataVencimento = c.getString(c.getColumnIndex("dataVencimento"));
            @SuppressLint("Range") Double valorTotal = c.getDouble(c.getColumnIndex("valorTotal"));
            @SuppressLint("Range") String numeroMonitores = c.getString(c.getColumnIndex("numeroMonitores"));
            @SuppressLint("Range") Double valorTransporte = c.getDouble(c.getColumnIndex("valorTransporte"));
            @SuppressLint("Range") Double desconto = c.getDouble(c.getColumnIndex("desconto"));


            chamado.setId(id);
            chamado.setNomeCliente(nomeCliente);
            chamado.setEndereco(endereco);
            chamado.setComplemento(complemento);
            chamado.setTelefone(telefone);
            chamado.setData(data);
            chamado.setHoraInicio(horaInicio);
            chamado.setHoraFim(horaFim);
            chamado.setDataVencimento(dataVencimento);
            chamado.setValorTotal(valorTotal);
            chamado.setNumeroMonitores(numeroMonitores);
            chamado.setValorTransporte(valorTransporte);
            chamado.setDesconto(desconto);

            chamados.add(chamado);
        }
            return chamados;
    }

}
